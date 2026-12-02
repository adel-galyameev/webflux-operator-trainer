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

/** Создавайте окно каждые два элемента или секунду; учитывайте пустое завершающее окно. */
@SuppressWarnings({"deprecation", "removal"})
public class WindowTimeoutExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.windowTimeout(2, Duration.ofSeconds(1)).concatMap(p -> p.collectList());
    }
}
