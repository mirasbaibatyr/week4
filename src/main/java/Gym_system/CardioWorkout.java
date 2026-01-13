package Gym_system;

public class CardioWorkout extends Workout {
    private double speedKmH;
    private int inclineLevel;

    public CardioWorkout(int id, String workoutName, int durationMinutes, int caloriesBurned, double speedKmH, int inclineLevel) {
        super(id, workoutName, durationMinutes, caloriesBurned); // Must be first line
        this.speedKmH = speedKmH;
        this.inclineLevel = inclineLevel;
    }

    @Override
    public void startSession() {
        System.out.println("Running Cardio Session on Treadmill at " + speedKmH + " km/h.");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " [Type: CARDIO, Incline: " + inclineLevel + "]";
    }


    public void checkHeartRate() {
        System.out.println("Cardio Monitor: Measuring heart rate...");
    }


    public void adjustIncline(int newLevel) {
        this.inclineLevel = newLevel;
        System.out.println("Incline adjusted to level " + inclineLevel);
    }
}