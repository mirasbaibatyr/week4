package Gym_system;

public class Equipment {
    private int id;
    private String name;
    private String condition;
    private boolean available;

    public Equipment(int id, String name, String condition, boolean available) {
        this.id = id;
        this.name = name;
        this.condition = condition;
        this.available = available;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCondition() { return condition; }
    public boolean isAvailable() { return available; }
    public String toString() {
        return "Equipment{id=" + id + ", name='" + name + "', condition='" + condition + "', available=" + available + "}";
    }
}