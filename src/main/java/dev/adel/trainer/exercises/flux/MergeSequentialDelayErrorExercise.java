package dev.adel.trainer.exercises.flux;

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

/** Объедините source и Flux.just(9) через mergeSequentialDelayError. Исследуйте порядок подписок и момент ошибки. */
@SuppressWarnings({"deprecation", "removal"})
public class MergeSequentialDelayErrorExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        // Условие и четыре кейса: docs/flux/mergeSequentialDelayError.md
        throw new UnsupportedOperationException("TODO: Flux.mergeSequentialDelayError");
    }
}
