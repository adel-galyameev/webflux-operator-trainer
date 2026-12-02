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

/** Адаптируйте callback API через Mono.create: значение, пустота или ошибка. */
@SuppressWarnings({"deprecation", "removal"})
public class CreateExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return Mono.create(sink -> { if (input.failure()) sink.error(new IllegalStateException("boom")); else if (input.values().isEmpty()) sink.success(); else sink.success(input.values().getFirst()); });
    }
}
