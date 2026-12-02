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

/** Превратите сигналы в данные: next:значение, complete или error:сообщение. */
@SuppressWarnings({"deprecation", "removal"})
public class MaterializeExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.materialize().map(s -> s.isOnNext() ? "next:" + s.get() : s.isOnError() ? "error:" + s.getThrowable().getMessage() : "complete");
    }
}
