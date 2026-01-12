package Gym_system;

public class FitnessClass {
    private int id;
    private String name;
    private Trainers trainer; // Связь с объектом Тренера
    private int maxParticipants;

    public FitnessClass(int id, String name, Trainers trainer, int maxParticipants) {
        this.id = id;
        this.name = name;
        this.trainer = trainer;
        this.maxParticipants = maxParticipants;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Trainers getTrainer() { return trainer; }
    public int getMaxParticipants() { return maxParticipants; }
    public String toString() {
        // Добавлена проверка на null для тренера во избежание ошибок
        String trainerName = (trainer != null) ? trainer.getName() : "None";
        return "FitnessClass{id=" + id + ", name='" + name + "', trainer=" + trainerName + ", maxParticipants=" + maxParticipants + "}";
    }
}
