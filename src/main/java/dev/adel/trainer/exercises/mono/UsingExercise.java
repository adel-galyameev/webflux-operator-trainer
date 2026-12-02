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

/** Создайте ресурс-счётчик, используйте source и увеличьте счётчик при освобождении. */
@SuppressWarnings({"deprecation", "removal"})
public class UsingExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        // Условие и четыре кейса: docs/mono/using.md
        throw new UnsupportedOperationException("TODO: Mono.using");
    }
}
