package com.fitness.tracker.facade;

public class FitnessAppFacade {
    private UserService userService;
    private WorkoutService workoutService;
    private ProgressService progressService;

    public FitnessAppFacade() {
        this.userService = new UserService();
        this.workoutService = new WorkoutService();
        this.progressService = new ProgressService();
    }

    public void startFullWorkoutSession(String username) {
        userService.loadUserProfile(username);
        workoutService.startWorkout();
    }

    public void endFullWorkoutSession(String username) {
        workoutService.endWorkout();
        progressService.saveProgress(username);
    }
}
