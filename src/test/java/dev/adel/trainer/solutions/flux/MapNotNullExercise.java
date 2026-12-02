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

/** Умножьте положительные значения на 10; остальные превратите в null и исключите. */
@SuppressWarnings({"deprecation", "removal"})
public class MapNotNullExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.mapNotNull(x -> x > 0 ? x * 10 : null);
    }
}
