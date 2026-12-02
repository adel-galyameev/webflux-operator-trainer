package dev.adel.trainer.solutions.mono;

import dev.adel.trainer.core.*;
import org.reactivestreams.Publisher;
import reactor.core.publisher.*;
import reactor.core.scheduler.Schedulers;
import reactor.core.observability.DefaultSignalListener;
import reactor.util.context.Context;
import reactor.util.function.Tuple2;
import reactor.util.retry.Retry;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Получите Optional через blockOptional, замените пустоту на 99. Только синхронная граница. */
@SuppressWarnings({"deprecation", "removal"})
public class BlockOptionalExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return Mono.fromCallable(() -> source.blockOptional(Duration.ofSeconds(1)).orElse(99));
    }
}
