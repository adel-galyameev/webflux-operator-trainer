package dev.adel.trainer.checks;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.*;
import reactor.test.StepVerifier;
import java.time.Duration;

/** Executable reading examples: compare asynchronous behavior under virtual time. */
class AsyncCompositionTest {
    private Mono<Integer> lookup(int id) { return Mono.delay(Duration.ofSeconds(4 - id)).thenReturn(id * 10); }
    @Test void flatMapEmitsInCompletionOrder() {
        StepVerifier.withVirtualTime(() -> Flux.just(1, 2, 3).flatMap(this::lookup))
                .expectSubscription().thenAwait(Duration.ofSeconds(4)).expectNext(30, 20, 10).verifyComplete();
    }
    @Test void flatMapSequentialSubscribesConcurrentlyButKeepsInputOrder() {
        StepVerifier.withVirtualTime(() -> Flux.just(1, 2, 3).flatMapSequential(this::lookup))
                .expectSubscription().thenAwait(Duration.ofSeconds(3)).expectNext(10, 20, 30).verifyComplete();
    }
    @Test void concatMapSubscribesToEachInnerOnlyAfterPreviousCompletes() {
        StepVerifier.withVirtualTime(() -> Flux.just(1, 2, 3).concatMap(this::lookup))
                .expectSubscription().expectNoEvent(Duration.ofSeconds(2)).thenAwait(Duration.ofSeconds(1)).expectNext(10)
                .thenAwait(Duration.ofSeconds(2)).expectNext(20).thenAwait(Duration.ofSeconds(1)).expectNext(30).verifyComplete();
    }
    @Test void switchMapCancelsOldInnerSources() {
        StepVerifier.withVirtualTime(() -> Flux.just(1, 2, 3).switchMap(this::lookup))
                .expectSubscription().thenAwait(Duration.ofSeconds(1)).expectNext(30).verifyComplete();
    }
    @Test void delayedErrorAllowsOtherInnerResultsToFinish() {
        StepVerifier.withVirtualTime(() -> Flux.just(1, 2, 3)
                        .flatMapDelayError(id -> id == 2 ? Mono.error(new IllegalArgumentException("bad id")) : lookup(id), 3, 1))
                .expectSubscription().thenAwait(Duration.ofSeconds(3)).expectNext(30, 10)
                .expectErrorMessage("bad id").verify();
    }
}
