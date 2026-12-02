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

/** Настройте две повторные попытки через Retry; верните исходную ошибку после исчерпания. */
@SuppressWarnings({"deprecation", "removal"})
public class RetryWhenExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.retryWhen(Retry.max(2).onRetryExhaustedThrow((s, r) -> r.failure()));
    }
}
