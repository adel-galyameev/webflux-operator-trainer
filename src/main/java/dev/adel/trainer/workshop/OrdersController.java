package dev.adel.trainer.workshop;

import dev.adel.trainer.exercises.webflux.WebFluxExercises;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Map;

@RestController
@RequestMapping("/workshop/orders")
public class OrdersController {
    private final WebFluxExercises exercises;
    public OrdersController(WebFluxExercises exercises) { this.exercises = exercises; }
    @GetMapping("/{id}") public Mono<Order> find(@PathVariable long id) {
        return Mono.defer(() -> exercises.find(id)).switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
    @GetMapping public Flux<Order> paid(@RequestParam(defaultValue = "0") int minimum) {
        return Flux.defer(() -> exercises.paid(minimum));
    }
    @GetMapping("/revenue") public Mono<Integer> revenue() { return Mono.defer(exercises::revenue); }
    @GetMapping("/customers") public Mono<Map<String, Integer>> customers() { return Mono.defer(exercises::byCustomer); }
    @PostMapping("/batch") public Flux<Order> batch(@RequestBody(required = false) Flux<Long> ids) { return Flux.defer(() -> exercises.batch(ids)); }
    @PostMapping("/{id}/pay") public Mono<Order> pay(@PathVariable long id) {
        return Mono.defer(() -> exercises.pay(id)).switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
    @ExceptionHandler(UnsupportedOperationException.class)
    @ResponseStatus(HttpStatus.NOT_IMPLEMENTED)
    public Map<String, String> todo(UnsupportedOperationException error) { return Map.of("message", error.getMessage()); }
}
