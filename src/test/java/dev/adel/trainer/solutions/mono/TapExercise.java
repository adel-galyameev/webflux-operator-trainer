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

/** Подключите SignalListener, увеличивающий счётчик на каждом onNext. */
@SuppressWarnings({"deprecation", "removal"})
public class TapExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.tap(() -> new DefaultSignalListener<Integer>() { @Override public void doOnNext(Integer value) { input.events().incrementAndGet(); } });
    }
}
