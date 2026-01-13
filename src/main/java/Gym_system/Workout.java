package Gym_system;

public class Workout {
    protected int id;
    protected String workoutName;
    protected int durationMinutes;
    protected int caloriesBurned;

    public Workout(int id, String workoutName, int durationMinutes, int caloriesBurned) {
        this.id = id;
        this.workoutName = workoutName;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }

    public void startSession() {
        System.out.println("Starting general workout: " + workoutName);
    }

    public String getDetails() {
        return "ID: " + id + " | " + workoutName + " (" + durationMinutes + " mins)";
    }

    public int calculateEfficiency() {
        // Simple calculation: calories per minute
        if (durationMinutes == 0) return 0;
        return caloriesBurned / durationMinutes;
    }

    @Override
    public String toString() {
        return "Workout{id=" + id + ", name='" + workoutName + "'}";
    }
}