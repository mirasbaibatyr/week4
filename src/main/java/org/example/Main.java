import Gym_system.Member;
import Gym_system.Trainers;
import Gym_system.Equipment;
import Gym_system.FitnessClass;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // Единые списки для всех сущностей
    private static ArrayList<Member> members = new ArrayList<>();
    private static ArrayList<Trainers> trainers = new ArrayList<>();
    private static ArrayList<Equipment> equipmentList = new ArrayList<>();
    private static ArrayList<FitnessClass> classes = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = getValidInt("Enter your choice: ");

            switch (choice) {
                // --- Members ---
                case 1: addMember(); break;
                case 2: viewAllMembers(); break;
                // --- Trainers ---
                case 3: addTrainer(); break;
                case 4: viewAllTrainers(); break;
                // --- Equipment (Новое) ---
                case 5: addEquipment(); break;
                case 6: viewAllEquipment(); break;
                // --- Fitness Classes (Новое) ---
                case 7: addFitnessClass(); break;
                case 8: viewAllClasses(); break;
                // --- Exit ---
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
        System.out.println("1. Add Member");
        System.out.println("2. View Members");
        System.out.println("3. Add Trainer");
        System.out.println("4. View Trainers");
        System.out.println("5. Add Equipment");
        System.out.println("6. View Equipment");
        System.out.println("7. Add Fitness Class");
        System.out.println("8. View Fitness Classes");
        System.out.println("0. Exit");
    }

    // --- MEMBER LOGIC ---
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

    // --- TRAINER LOGIC ---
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

    // --- EQUIPMENT LOGIC (Объединенная часть) ---
    private static void addEquipment() {
        System.out.println("\n--- Add New Equipment ---");
        int id = getValidInt("Enter Equipment ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Condition (e.g., New/Used): ");
        String condition = scanner.next();

        System.out.print("Is Available? (true/false): ");
        while (!scanner.hasNextBoolean()) {
            System.out.println("Invalid input. Type 'true' or 'false'.");
            scanner.next();
        }
        boolean available = scanner.nextBoolean();

        equipmentList.add(new Equipment(id, name, condition, available));
        System.out.println("Equipment added successfully!");
    }

    private static void viewAllEquipment() {
        System.out.println("\n--- All Equipment ---");
        if (equipmentList.isEmpty()) System.out.println("No equipment found.");
        else for (Equipment e : equipmentList) System.out.println(e);
    }

    // --- FITNESS CLASS LOGIC (Объединенная часть) ---
    private static void addFitnessClass() {
        System.out.println("\n--- Add New Fitness Class ---");

        // Сначала проверяем, есть ли тренеры, так как класс требует тренера
        if (trainers.isEmpty()) {
            System.out.println("Error: No trainers available. Add a trainer first!");
            return;
        }

        int id = getValidInt("Enter Class ID: ");
        System.out.print("Enter Class Name: ");
        String name = scanner.next();

        // Логика связывания: Пользователь вводит ID тренера
        System.out.println("Available Trainers:");
        viewAllTrainers();
        int trainerId = getValidInt("Enter Trainer ID for this class: ");

        Trainers selectedTrainer = null;
        for (Trainers t : trainers) {
            if (t.getId() == trainerId) {
                selectedTrainer = t;
                break;
            }
        }

        if (selectedTrainer == null) {
            System.out.println("Error: Trainer with ID " + trainerId + " not found.");
            return;
        }

        int maxParticipants = getValidInt("Enter Max Participants: ");

        classes.add(new FitnessClass(id, name, selectedTrainer, maxParticipants));
        System.out.println("Fitness Class added successfully assigned to " + selectedTrainer.getName() + "!");
    }

    private static void viewAllClasses() {
        System.out.println("\n--- All Fitness Classes ---");
        if (classes.isEmpty()) System.out.println("No classes found.");
        else for (FitnessClass fc : classes) System.out.println(fc);
    }

    // --- HELPER ---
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
