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

/** Объедините отсортированный source и [1,4] через mergeComparingDelayError. Priority выбирает минимум только среди доступных сейчас элементов. */
@SuppressWarnings({"deprecation", "removal"})
public class MergeComparingDelayErrorExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        // Условие и четыре кейса: docs/flux/mergeComparingDelayError.md
        throw new UnsupportedOperationException("TODO: Flux.mergeComparingDelayError");
    }
}
