package dev.adel.trainer.core;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.publisher.BaseSubscriber;
import reactor.core.publisher.Flux;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public final class Support {
    private Support() {}
    public static CompletableFuture<Integer> future(Input input) {
        try { return CompletableFuture.completedFuture(input.valueOrNull()); }
        catch (RuntimeException e) { return CompletableFuture.failedFuture(e); }
    }
    /** Учебный мост. В прикладном коде предпочитайте композицию без ручного subscribe. */
    public static Flux<Integer> subscribe(Publisher<Integer> source, boolean with) {
        return Flux.create(sink -> {
            if (with) {
                var subscriber = new BaseSubscriber<Integer>() {
                    @Override protected void hookOnSubscribe(Subscription subscription) { requestUnbounded(); }
                    @Override protected void hookOnNext(Integer value) { sink.next(value); }
                    @Override protected void hookOnComplete() { sink.complete(); }
                    @Override protected void hookOnError(Throwable error) { sink.error(error); }
                };
                sink.onCancel(subscriber::cancel);
                Flux.from(source).subscribeWith(subscriber);
            } else {
                sink.onCancel(Flux.from(source).subscribe(sink::next, sink::error, sink::complete));
            }
        });
    }
    /** Stable map ordering makes expected values independent of HashMap iteration. */
    public static String render(Object value) {
        if (value instanceof Map<?, ?> map) {
            var sorted = new TreeMap<String, String>();
            map.forEach((k, v) -> sorted.put(render(k), render(v)));
            return sorted.toString();
        }
        if (value instanceof Collection<?> collection) return collection.stream().map(Support::render).toList().toString();
        return String.valueOf(value);
    }
}
