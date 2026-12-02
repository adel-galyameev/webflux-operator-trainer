package dev.adel.trainer.web;

import dev.adel.trainer.core.Catalog;
import org.junit.jupiter.api.*;
import org.springframework.test.web.reactive.server.WebTestClient;

class TrainerControllerTest {
    private final WebTestClient client = WebTestClient.bindToController(new TrainerController(new Catalog())).build();
    @Test void catalogListsAllOperators() {
        client.get().uri("/api/lessons").exchange().expectStatus().isOk()
                .expectBody().jsonPath("$.length()").isEqualTo(308);
    }
    @Test void searchFindsMonoAndFlux() {
        client.get().uri("/api/lessons?q=.map").exchange().expectStatus().isOk()
                .expectBody().jsonPath("$.length()").isEqualTo(4);
    }
    @Test void lessonContainsFourCases() {
        client.get().uri("/api/lessons/Mono.map").exchange().expectStatus().isOk()
                .expectBody().jsonPath("$.examples.length()").isEqualTo(4)
                .jsonPath("$.examples[0].values[0]").isEqualTo("20");
    }
    @Test void unknownOperatorReturns404() {
        client.get().uri("/api/lessons/not-found").exchange().expectStatus().isNotFound();
    }
    @Test void invalidScenarioReturns400() {
        client.get().uri("/api/lessons/Mono.map/run?scenario=99").exchange().expectStatus().isBadRequest();
    }
}
