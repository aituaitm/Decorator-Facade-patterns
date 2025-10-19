package com.fitness.tracker;

import com.fitness.tracker.decorator.*;
import com.fitness.tracker.facade.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Demo ===");
        Workout basicWorkout = new BasicWorkout();
        Workout warmupWorkout = new WarmupDecorator(basicWorkout);
        Workout fullWorkout = new CooldownDecorator(warmupWorkout);

        fullWorkout.start();

        System.out.println("\n=== Facade Pattern Demo ===");
        FitnessAppFacade appFacade = new FitnessAppFacade();

        appFacade.startFullWorkoutSession("Akbota");
        appFacade.endFullWorkoutSession("Akbota");
    }
}
