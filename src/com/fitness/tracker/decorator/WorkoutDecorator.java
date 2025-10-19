package com.fitness.tracker.decorator;

public abstract class WorkoutDecorator implements Workout {
    protected Workout decoratedWorkout;

    public WorkoutDecorator(Workout decoratedWorkout) {
        this.decoratedWorkout = decoratedWorkout;
    }

    @Override
    public void start() {
        decoratedWorkout.start();
    }
}
