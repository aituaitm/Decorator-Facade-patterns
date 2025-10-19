package com.fitness.tracker.decorator;

public class BasicWorkout implements Workout {
    @Override
    public void start() {
        System.out.println("Starting basic workout routine...");
    }
}
