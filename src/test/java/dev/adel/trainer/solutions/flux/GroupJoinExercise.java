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

/** Создайте для каждого левого элемента группу совпадающих правых элементов и разверните суммы. */
@SuppressWarnings({"deprecation", "removal"})
public class GroupJoinExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return source.groupJoin(Flux.just(10, 20), x -> Mono.never(), y -> Mono.never(), (x, right) -> right.map(y -> x + y)).flatMap(p -> p);
    }
}
