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

/** Добавьте время между сигналами, затем извлеките исходные значения из Tuple2. */
@SuppressWarnings({"deprecation", "removal"})
public class ElapsedExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.elapsed().map(Tuple2::getT2);
    }
}
