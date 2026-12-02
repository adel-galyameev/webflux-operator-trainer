package dev.adel.trainer.exercises.webflux;

import dev.adel.trainer.workshop.*;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Map;

/** Практические HTTP-задания: docs/WEBFLUX.md. Нельзя вызывать block() и subscribe(). */
@Component
public class WebFluxExercises {
    protected final OrderRepository repository;
    public WebFluxExercises() { this(new OrderRepository()); }
    public WebFluxExercises(OrderRepository repository) { this.repository = repository; }

    /** Найдите заказ; пустой результат должен остаться пустым для ответа 404. */
    public Mono<Order> find(long id) { throw new UnsupportedOperationException("TODO: find"); }

    /** Верните оплаченные заказы с amount >= minimum в порядке id. */
    public Flux<Order> paid(int minimum) { throw new UnsupportedOperationException("TODO: paid"); }

    /** Сумма оплаченных заказов, 0 при отсутствии заказов. */
    public Mono<Integer> revenue() { throw new UnsupportedOperationException("TODO: revenue"); }

    /** Сумма оплаченных заказов по каждому клиенту. */
    public Mono<Map<String, Integer>> byCustomer() { throw new UnsupportedOperationException("TODO: byCustomer"); }

    /** Последовательно найдите входные id (concatMap), пропустите отсутствующие, сохраните дубликаты. */
    public Flux<Order> batch(Flux<Long> ids) { throw new UnsupportedOperationException("TODO: batch"); }

    /** Асинхронно отметьте заказ оплаченным, сохраните его. Несуществующий заказ — пустота. */
    public Mono<Order> pay(long id) { throw new UnsupportedOperationException("TODO: pay"); }
}
