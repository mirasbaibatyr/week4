import Gym_system.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Member> members = new ArrayList<>();
    private static ArrayList<Trainers> trainers = new ArrayList<>();
    private static ArrayList<Equipment> equipmentList = new ArrayList<>();
    private static ArrayList<FitnessClass> classes = new ArrayList<>();

    private static ArrayList<Workout> workouts = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = getValidInt("Enter your choice: ");

            switch (choice) {
                case 1: addMember(); break;
                case 2: viewAllMembers(); break;
                case 3: addTrainer(); break;
                case 4: viewAllTrainers(); break;
                case 5: addEquipment(); break;
                case 6: viewAllEquipment(); break;
                case 7: addFitnessClass(); break;
                case 8: viewAllClasses(); break;

                case 9: addParentWorkout(); break;
                case 10: addChildCardio(); break;
                case 11: addChildStrength(); break;
                case 12: viewAllWorkouts(); break;
                case 13: demoPolymorphism(); break;
                case 14: filterWorkoutsByType(); break;

                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== UNIFIED GYM SYSTEM ===");
        System.out.println("--- Standard Management ---");
        System.out.println("1. Add Member");
        System.out.println("2. View Members");
        System.out.println("3. Add Trainer");
        System.out.println("4. View Trainers");
        System.out.println("5. Add Equipment");
        System.out.println("6. View Equipment");
        System.out.println("7. Add Fitness Class");
        System.out.println("8. View Fitness Classes");
        System.out.println("--- Workout Management (Inheritance) ---");
        System.out.println("9. Add General Workout (Parent)");
        System.out.println("10. Add Cardio Workout (Child 1)");
        System.out.println("11. Add Strength Workout (Child 2)");
        System.out.println("12. View All Workouts (Polymorphic Print)");
        System.out.println("13. Demo Polymorphism (Execute Actions)");
        System.out.println("14. Filter by Type (Downcasting)");
        System.out.println("0. Exit");
    }

    private static void addParentWorkout() {
        System.out.println("\n--- Add General Workout ---");
        int id = getValidInt("ID: ");
        System.out.print("Name: ");
        String name = scanner.next();
        int mins = getValidInt("Duration (mins): ");
        int cals = getValidInt("Calories: ");

        workouts.add(new Workout(id, name, mins, cals));
        System.out.println("General workout added.");
    }

    private static void addChildCardio() {
        System.out.println("\n--- Add Cardio Workout ---");
        int id = getValidInt("ID: ");
        System.out.print("Name: ");
        String name = scanner.next();
        int mins = getValidInt("Duration (mins): ");
        int cals = getValidInt("Calories: ");

        System.out.print("Speed (km/h): ");
        double speed = scanner.nextDouble();
        int incline = getValidInt("Incline Level (1-10): ");

        workouts.add(new CardioWorkout(id, name, mins, cals, speed, incline));
        System.out.println("Cardio workout added.");
    }


    private static void addChildStrength() {
        System.out.println("\n--- Add Strength Workout ---");

        int id = getValidInt("ID: ");
        System.out.print("Name: ");
        String name = scanner.next();
        int mins = getValidInt("Duration (mins): ");
        int cals = getValidInt("Calories: ");


        System.out.print("Weight (kg): ");
        double weight = scanner.nextDouble();
        int sets = getValidInt("Total Sets: ");

        workouts.add(new StrengthWorkout(id, name, mins, cals, weight, sets));
        System.out.println("Strength workout added.");
    }

    private static void viewAllWorkouts() {
        System.out.println("\n--- All Workouts ---");
        if (workouts.isEmpty()) System.out.println("No workouts recorded.");

        for (Workout w : workouts) {

            System.out.println(w.getDetails());
        }
    }

    private static void demoPolymorphism() {
        System.out.println("\n--- Polymorphism Demo (Starting Sessions) ---");
        if (workouts.isEmpty()) {
            System.out.println("Add workouts first to see the demo.");
            return;
        }

        for (Workout w : workouts) {
            System.out.print("Object [" + w.getClass().getSimpleName() + "]: ");
            w.startSession();
        }
    }

    private static void filterWorkoutsByType() {
        System.out.println("\nSelect type to filter: 1. Cardio, 2. Strength");
        int type = getValidInt("Selection: ");

        System.out.println("--- Filtered Results ---");
        for (Workout w : workouts) {
            if (type == 1 && w instanceof CardioWorkout) {
                CardioWorkout cw = (CardioWorkout) w;
                System.out.println("Found Cardio: " + cw.getDetails());
                cw.checkHeartRate(); // Child-specific method
            }
            else if (type == 2 && w instanceof StrengthWorkout) {
                StrengthWorkout sw = (StrengthWorkout) w;
                System.out.println("Found Strength: " + sw.getDetails());
                sw.chalkUp();
            }
        }
    }

    private static void addMember() {
        System.out.println("\n--- Add New Member ---");
        int id = getValidInt("Enter Member ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.next();
        int age = getValidInt("Enter Age: ");
        System.out.print("Is Active? (true/false): ");
        while (!scanner.hasNextBoolean()) {
            System.out.println("Invalid input. Type 'true' or 'false'.");
            scanner.next();
        }
        boolean active = scanner.nextBoolean();
        members.add(new Member(id, name, age, active));
        System.out.println("Member added successfully!");
    }

    private static void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        if (members.isEmpty()) System.out.println("No members found.");
        else for (Member m : members) System.out.println(m);
    }

    private static void addTrainer() {
        System.out.println("\n--- Add New Trainer ---");
        int id = getValidInt("Enter Trainer ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Specialization: ");
        String spec = scanner.next();
        int exp = getValidInt("Enter Years of Experience: ");
        trainers.add(new Trainers(id, name, spec, exp));
        System.out.println("Trainer added successfully!");
    }

    private static void viewAllTrainers() {
        System.out.println("\n--- All Trainers ---");
        if (trainers.isEmpty()) System.out.println("No trainers found.");
        else for (Trainers t : trainers) System.out.println(t);
    }

    private static void addEquipment() {
        System.out.println("\n--- Add New Equipment ---");
        int id = getValidInt("Enter Equipment ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Condition: ");
        String condition = scanner.next();
        System.out.print("Is Available? (true/false): ");
        while (!scanner.hasNextBoolean()) { scanner.next(); }
        boolean available = scanner.nextBoolean();
        equipmentList.add(new Equipment(id, name, condition, available));
        System.out.println("Equipment added successfully!");
    }

    private static void viewAllEquipment() {
        System.out.println("\n--- All Equipment ---");
        if (equipmentList.isEmpty()) System.out.println("No equipment found.");
        else for (Equipment e : equipmentList) System.out.println(e);
    }

    private static void addFitnessClass() {
        System.out.println("\n--- Add New Fitness Class ---");
        if (trainers.isEmpty()) {
            System.out.println("Error: No trainers available.");
            return;
        }
        int id = getValidInt("Enter Class ID: ");
        System.out.print("Enter Class Name: ");
        String name = scanner.next();
        System.out.println("Available Trainers:");
        viewAllTrainers();
        int trainerId = getValidInt("Enter Trainer ID: ");
        Trainers selectedTrainer = null;
        for (Trainers t : trainers) {
            if (t.getId() == trainerId) { selectedTrainer = t; break; }
        }
        if (selectedTrainer == null) {
            System.out.println("Error: Trainer not found.");
            return;
        }
        int maxParticipants = getValidInt("Enter Max Participants: ");
        classes.add(new FitnessClass(id, name, selectedTrainer, maxParticipants));
        System.out.println("Class added!");
    }

    private static void viewAllClasses() {
        System.out.println("\n--- All Fitness Classes ---");
        if (classes.isEmpty()) System.out.println("No classes found.");
        else for (FitnessClass fc : classes) System.out.println(fc);
    }

    private static int getValidInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Error: Please enter a valid number.");
            System.out.print(prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }
}