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

/** Адаптируйте callback источник: выдайте входные значения или ошибку. Для push предполагается один поток-производитель. */
@SuppressWarnings({"deprecation", "removal"})
public class CreateExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Flux<Integer> source = input.flux();
        return Flux.create(sink -> { if (input.failure()) sink.error(new IllegalStateException("boom")); else { input.values().forEach(sink::next); sink.complete(); } });
    }
}
