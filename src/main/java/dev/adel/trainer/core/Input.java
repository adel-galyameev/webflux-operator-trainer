package dev.adel.trainer.core;

import reactor.core.publisher.Flux;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public record Input(List<Integer> values, boolean failure, AtomicInteger events, Publisher<Integer> publisher) {
    public Input(List<Integer> values, boolean failure, AtomicInteger events) { this(values, failure, events, null); }
    public static Input from(Publisher<Integer> source) { return new Input(List.of(), false, new AtomicInteger(), source); }
    public Input { values = List.copyOf(values); }
    public static Input scenario(String type, int scenario) {
        List<Integer> values = switch (scenario) {
            case 0 -> type.equals("Mono") ? List.of(2) : List.of(1, 2, 3);
            case 1, 3 -> List.of();
            case 2 -> type.equals("Mono") ? List.of(-1) : List.of(-1, 0, 2, 2);
            default -> throw new IllegalArgumentException("scenario must be 0..3");
        };
        return new Input(values, scenario == 3, new AtomicInteger());
    }
    public Flux<Integer> flux() {
        if (publisher != null) return Flux.from(publisher);
        return failure ? Flux.error(new IllegalStateException("boom")) : Flux.fromIterable(values);
    }
    public Mono<Integer> mono() { return flux().next(); }
    public List<Integer> checkedValues() {
        if (failure) throw new IllegalStateException("boom");
        return values;
    }
    public Integer valueOrNull() {
        return checkedValues().isEmpty() ? null : values.getFirst();
    }
}
