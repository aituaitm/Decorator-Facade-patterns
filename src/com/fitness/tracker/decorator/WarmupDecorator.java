package com.fitness.tracker.decorator;

public class WarmupDecorator extends WorkoutDecorator {

    public WarmupDecorator(Workout decoratedWorkout) {
        super(decoratedWorkout);
    }

    @Override
    public void start() {
        System.out.println("Performing warm-up exercises...");
        super.start();
    }
}
