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

/** Дождитесь завершения источника и Mono.just(9), не выдавая значений. Для DelayError ошибка откладывается до завершения остальных. */
@SuppressWarnings({"deprecation", "removal"})
public class WhenDelayErrorExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return Mono.whenDelayError(source, Mono.just(9));
    }
}
