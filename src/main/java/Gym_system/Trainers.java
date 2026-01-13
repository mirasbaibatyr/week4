package Gym_system;

public class Trainers {
    private int id;
    private String name;
    private String specialization;
    private int experienceYears;

    public Trainers(int id, String name, String specialization, int experienceYears) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperienceYears() { return experienceYears; }
    public String toString() {
        return "Trainer{id=" + id + ", name='" + name + "', specialization='" + specialization + "', exp=" + experienceYears + "}";
    }
}