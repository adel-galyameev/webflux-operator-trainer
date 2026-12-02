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

/** Получите множитель 10 из Context и примените его при подписке. */
@SuppressWarnings({"deprecation", "removal"})
public class TransformDeferredContextualExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.transformDeferredContextual((p, ctx) -> p.map(x -> x * ctx.<Integer>get("factor"))).contextWrite(Context.of("factor", 10));
    }
}
