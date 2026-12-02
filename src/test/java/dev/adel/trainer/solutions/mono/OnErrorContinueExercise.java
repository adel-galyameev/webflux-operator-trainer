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

/** Пропустите элементы 2, вызвавшие ошибку в map, и продолжите обработку остальных. */
@SuppressWarnings({"deprecation", "removal"})
public class OnErrorContinueExercise implements Exercise {
    @Override
    public Publisher<?> apply(Input input) {
        Mono<Integer> source = input.mono();
        return source.map(x -> { if (x == 2) throw new IllegalArgumentException("bad item"); return x; }).onErrorContinue((e, x) -> {});
    }
}
