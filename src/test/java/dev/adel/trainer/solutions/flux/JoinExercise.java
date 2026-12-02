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

/** Соедините перекрывающиеся по времени элементы с [10,20]; интервалы остаются открытыми. */
@SuppressWarnings({"deprecation", "removal"})
public class JoinExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.join(Flux.just(10, 20), x -> Mono.never(), y -> Mono.never(), Integer::sum);
    }
}
