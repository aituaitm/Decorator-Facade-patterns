package com.fitness.tracker.decorator;

public class CooldownDecorator extends WorkoutDecorator {

    public CooldownDecorator(Workout decoratedWorkout) {
        super(decoratedWorkout);
    }

    @Override
    public void start() {
        super.start();
        System.out.println("Doing cool-down stretches...");
    }
}
