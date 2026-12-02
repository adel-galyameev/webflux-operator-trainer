package dev.adel.trainer.core;

import org.reactivestreams.Publisher;

@FunctionalInterface
public interface Exercise {
    Publisher<?> apply(Input input);
}
