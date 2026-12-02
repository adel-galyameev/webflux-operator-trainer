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

/** Рекурсивно порождайте x-1 для положительных значений. Сравните обход в ширину expand и в глубину expandDeep. */
@SuppressWarnings({"deprecation", "removal"})
public class ExpandDeepExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.expandDeep(x -> x > 0 ? Mono.just(x - 1) : Mono.empty());
    }
}
