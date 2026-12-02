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

/** Создавайте преобразование умножения на 10 отдельно для каждой подписки. */
@SuppressWarnings({"deprecation", "removal"})
public class TransformDeferredExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        // Условие и четыре кейса: docs/mono/transformDeferred.md
        throw new UnsupportedOperationException("TODO: Mono.transformDeferred");
    }
}
