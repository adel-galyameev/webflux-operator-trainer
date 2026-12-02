package dev.adel.trainer.web;

import dev.adel.trainer.exercises.webflux.WebFluxExercises;
import dev.adel.trainer.workshop.*;
import org.junit.jupiter.api.DynamicTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import java.util.*;
import java.util.function.*;

class WebFluxChecks {
    static List<DynamicTest> tests(Supplier<WebFluxExercises> factory) {
        Map<String, Consumer<WebTestClient>> checks = new LinkedHashMap<>();
        checks.put("find / найден", c -> c.get().uri("/workshop/orders/1").exchange().expectStatus().isOk().expectBody().jsonPath("$.customer").isEqualTo("Анна"));
        checks.put("find / отсутствует", c -> c.get().uri("/workshop/orders/999").exchange().expectStatus().isNotFound());
        checks.put("find / отрицательный id", c -> c.get().uri("/workshop/orders/-1").exchange().expectStatus().isNotFound());
        checks.put("paid / только оплаченные", c -> c.get().uri("/workshop/orders").exchange().expectStatus().isOk().expectBody().jsonPath("$.length()").isEqualTo(3).jsonPath("$[0].id").isEqualTo(1));
        checks.put("paid / включительная граница", c -> c.get().uri("/workshop/orders?minimum=100").exchange().expectStatus().isOk().expectBody().jsonPath("$.length()").isEqualTo(2));
        checks.put("paid / пусто", c -> c.get().uri("/workshop/orders?minimum=999").exchange().expectStatus().isOk().expectBody().json("[]"));
        checks.put("revenue / сумма", c -> c.get().uri("/workshop/orders/revenue").exchange().expectStatus().isOk().expectBody(Integer.class).isEqualTo(450));
        checks.put("customers / группировка", c -> c.get().uri("/workshop/orders/customers").exchange().expectStatus().isOk().expectBody().json("{\"Анна\":400,\"Вера\":50}"));
        checks.put("batch / порядок и пропуск", c -> c.post().uri("/workshop/orders/batch").bodyValue(List.of(3, 999, 1, 3)).exchange().expectStatus().isOk().expectBody().jsonPath("$.length()").isEqualTo(3).jsonPath("$[0].id").isEqualTo(3).jsonPath("$[1].id").isEqualTo(1).jsonPath("$[2].id").isEqualTo(3));
        checks.put("batch / пусто", c -> c.post().uri("/workshop/orders/batch").bodyValue(List.of()).exchange().expectStatus().isOk().expectBody().json("[]"));
        checks.put("batch / все отсутствуют", c -> c.post().uri("/workshop/orders/batch").bodyValue(List.of(888, 999)).exchange().expectStatus().isOk().expectBody().json("[]"));
        checks.put("pay / сохранение", c -> {
            c.post().uri("/workshop/orders/2/pay").exchange().expectStatus().isOk().expectBody().jsonPath("$.paid").isEqualTo(true);
            c.get().uri("/workshop/orders/revenue").exchange().expectStatus().isOk().expectBody(Integer.class).isEqualTo(700);
        });
        checks.put("pay / повторная оплата", c -> {
            c.post().uri("/workshop/orders/1/pay").exchange().expectStatus().isOk();
            c.get().uri("/workshop/orders/revenue").exchange().expectStatus().isOk().expectBody(Integer.class).isEqualTo(450);
        });
        checks.put("pay / отсутствует", c -> c.post().uri("/workshop/orders/999/pay").exchange().expectStatus().isNotFound());
        return checks.entrySet().stream().map(entry -> DynamicTest.dynamicTest(entry.getKey(), () ->
                entry.getValue().accept(WebTestClient.bindToController(new OrdersController(factory.get())).build()))).toList();
    }
}
