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

/** Добавьте doOnDiscard: увеличивайте input.events() при соответствующем событии. Значения не меняйте. */
@SuppressWarnings({"deprecation", "removal"})
public class DoOnDiscardExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        AtomicInteger events = input.events();
        return source.doOnDiscard(Integer.class, x -> events.incrementAndGet());
    }
}
