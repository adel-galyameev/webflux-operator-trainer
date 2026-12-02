package dev.adel.trainer.solutions.flux;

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

/** Комбинируйте последние значения source и Mono.just(10). Синхронный source подписывается первым и успевает завершиться. */
@SuppressWarnings({"deprecation", "removal"})
public class CombineLatestExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return Flux.combineLatest(source, Mono.just(10), Integer::sum);
    }
}
