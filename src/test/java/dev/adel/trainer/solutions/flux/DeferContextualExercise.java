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

/** Создайте источник с множителем 10, прочитанным из Context. */
@SuppressWarnings({"deprecation", "removal"})
public class DeferContextualExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return Flux.deferContextual(ctx -> source.map(x -> x * ctx.<Integer>get("factor"))).contextWrite(Context.of("factor", 10));
    }
}
