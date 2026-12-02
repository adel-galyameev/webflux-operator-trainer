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

/** Выдавайте один элемент итератора за вызов генератора; завершите после последнего. */
@SuppressWarnings({"deprecation", "removal"})
public class GenerateExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return Flux.generate(() -> input.checkedValues().iterator(), (it, sink) -> { if (it.hasNext()) sink.next(it.next()); else sink.complete(); return it; });
    }
}
