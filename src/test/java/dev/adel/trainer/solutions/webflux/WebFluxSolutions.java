package dev.adel.trainer.solutions.webflux;

import dev.adel.trainer.exercises.webflux.WebFluxExercises;
import dev.adel.trainer.workshop.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Map;

public class WebFluxSolutions extends WebFluxExercises {
    @Override public Mono<Order> find(long id) { return repository.findById(id); }
    @Override public Flux<Order> paid(int minimum) {
        return repository.findAll().filter(Order::paid).filter(o -> o.amount() >= minimum);
    }
    @Override public Mono<Integer> revenue() { return paid(0).map(Order::amount).reduce(0, Integer::sum); }
    @Override public Mono<Map<String, Integer>> byCustomer() {
        return paid(0).groupBy(Order::customer)
                .flatMap(group -> group.map(Order::amount).reduce(0, Integer::sum).map(sum -> Map.entry(group.key(), sum)))
                .collectMap(Map.Entry::getKey, Map.Entry::getValue);
    }
    @Override public Flux<Order> batch(Flux<Long> ids) { return ids.concatMap(repository::findById); }
    @Override public Mono<Order> pay(long id) {
        return repository.findById(id).map(o -> new Order(o.id(), o.customer(), o.amount(), true))
                .flatMap(repository::save);
    }
}
