package Gym_system;

public class StrengthWorkout extends Workout {
    private double weightKg;
    private int sets;

    public StrengthWorkout(int id, String workoutName, int durationMinutes, int caloriesBurned, double weightKg, int sets) {
        super(id, workoutName, durationMinutes, caloriesBurned);
        this.weightKg = weightKg;
        this.sets = sets;
    }

    @Override
    public void startSession() {
        System.out.println("Starting Strength Training: Lifting " + weightKg + "kg for " + sets + " sets.");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " [Type: STRENGTH, Weight: " + weightKg + "kg]";
    }

    public double getOneRepMax() {
        // Epley formula approximation
        return weightKg * (1 + (0.033 * 1)); // Assuming 1 rep for simplicity here
    }

    public void chalkUp() {
        System.out.println("Applying chalk to hands for better grip...");
    }
}