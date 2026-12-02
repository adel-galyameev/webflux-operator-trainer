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

/** Если первый элемент отрицательный, измените знак всех элементов; иначе сохраните их. */
@SuppressWarnings({"deprecation", "removal"})
public class SwitchOnFirstExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.switchOnFirst((signal, p) -> signal.hasValue() && signal.get() < 0 ? p.map(x -> -x) : p);
    }
}
