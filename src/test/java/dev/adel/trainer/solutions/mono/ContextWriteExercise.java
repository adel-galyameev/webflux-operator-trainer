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

/** Передайте factor=10 через Context в асинхронное преобразование. */
@SuppressWarnings({"deprecation", "removal"})
public class ContextWriteExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.flatMap(x -> Mono.deferContextual(ctx -> Mono.just(x * ctx.<Integer>get("factor")))).contextWrite(Context.of("factor", 10));
    }
}
