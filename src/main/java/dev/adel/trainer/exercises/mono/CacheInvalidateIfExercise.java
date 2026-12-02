package dev.adel.trainer.exercises.mono;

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

/** Кэшируйте значение; инвалидируйте отрицательный кэш при следующей подписке. Пустой источник приводит к NoSuchElementException. */
@SuppressWarnings({"deprecation", "removal"})
public class CacheInvalidateIfExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        // Условие и четыре кейса: docs/mono/cacheInvalidateIf.md
        throw new UnsupportedOperationException("TODO: Mono.cacheInvalidateIf");
    }
}
