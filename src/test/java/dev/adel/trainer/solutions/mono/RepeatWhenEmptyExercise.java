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

/** Повторите пустой Mono максимум два раза; исчерпание повторов замените на 99, исходную ошибку сохраните. */
@SuppressWarnings({"deprecation", "removal"})
public class RepeatWhenEmptyExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.repeatWhenEmpty(2, attempts -> attempts).onErrorResume(IllegalStateException.class, e -> "Exceeded maximum number of repeats".equals(e.getMessage()) ? Mono.just(99) : Mono.error(e));
    }
}
