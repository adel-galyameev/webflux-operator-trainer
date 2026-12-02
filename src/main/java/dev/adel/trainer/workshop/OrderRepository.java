package dev.adel.trainer.workshop;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;

/** In-memory reactive fake: no database or Docker is required. */
public class OrderRepository {
    private final ConcurrentSkipListMap<Long, Order> orders = new ConcurrentSkipListMap<>();
    public OrderRepository() {
        List.of(new Order(1, "Анна", 100, true), new Order(2, "Борис", 250, false),
                new Order(3, "Анна", 300, true), new Order(4, "Вера", 50, true))
                .forEach(order -> orders.put(order.id(), order));
    }
    public Flux<Order> findAll() { return Flux.defer(() -> Flux.fromIterable(orders.values())); }
    public Mono<Order> findById(long id) { return Mono.defer(() -> Mono.justOrEmpty(orders.get(id))); }
    public Mono<Order> save(Order order) { return Mono.fromSupplier(() -> { orders.put(order.id(), order); return order; }); }
}
