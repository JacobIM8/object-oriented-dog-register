package realhw5;

import java.util.Scanner;

public class AnimalCollectionFE {
    private static Scanner keyboard = new Scanner(System.in);
    private static AnimalCollection aCollection = new AnimalCollection();

    public static void main(String[] args) {
        System.out.println("Welcome to the Animal Collection!");

        boolean running = true;
        while (running) {
            System.out.println("Enter 1. To Add an Animal.");
            System.out.println("Enter 2. To Remove an Animal.");
            System.out.println("Enter 9. To Quit.");
            String input = keyboard.nextLine();

            switch (input) {
                case "1":
                    Animal toAdd = createAnimal();
                    aCollection.addAnimal(toAdd);
                    break;
                case "2":
                    Animal toRemove = createAnimal();
                    aCollection.removeAnimal(toRemove);
                    break;
                case "9":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }

            aCollection.printAnimals();
        }

        System.out.println("Goodbye");
    }

    private static Animal createAnimal() {
        System.out.println("Enter the kind of Animal.");
        System.out.println("1. For Animal");
        System.out.println("2. For Cat");
        System.out.println("3. For Dog");
        System.out.println("4. For House Cat");
        System.out.println("5. For Leopard");
        System.out.println("6. For Domestic Dog");
        System.out.println("7. For Wolf");
        String kind = keyboard.nextLine();

        System.out.println("Enter the Animal's Name");
        String name = keyboard.nextLine();

        System.out.println("Enter the Animal's Weight");
        double weight = safeReadDouble();

        switch (kind) {
            case "1":
                return new Animal(name, weight);
            case "2":
                Mood mood = promptMood();
                return new Cat(name, weight, mood);
            case "3":
                int energy = promptEnergy();
                return new Dog(name, weight, energy);
            case "4":
                Mood hcMood = promptMood();
                CType hcType = promptCType();
                return new HouseCat(name, weight, hcMood, hcType);
            case "5":
                Mood lpMood = promptMood();
                int spots = promptSpots();
                return new Leopard(name, weight, lpMood, spots);
            case "6":
                int ddEnergy = promptEnergy();
                DType dType = promptDType();
                return new DomesticDog(name, weight, ddEnergy, dType);
            case "7":
                int wolfEnergy = promptEnergy();
                System.out.println("Enter the pack leader's name:");
                String pln = keyboard.nextLine();
                return new Wolf(name, weight, wolfEnergy, pln);
            default:
                System.out.println("Invalid animal type. Defaulting to basic Animal.");
                return new Animal(name, weight);
        }
    }

    // -------------------- Helpers --------------------

    private static double safeReadDouble() {
        while (true) {
            try {
                String input = keyboard.nextLine();
                double val = Double.parseDouble(input);
                return val > 0 ? val : 1;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number:");
            }
        }
    }

    private static int promptEnergy() {
        System.out.println("Enter the Dog's Energy Level (1-100):");
        while (true) {
            try {
                int val = Integer.parseInt(keyboard.nextLine());
                if (val < 1) return 1;
                if (val > 100) return 100;
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer between 1 and 100:");
            }
        }
    }

    private static int promptSpots() {
        System.out.println("Enter the Leopard's number of spots (>= 1):");
        while (true) {
            try {
                int val = Integer.parseInt(keyboard.nextLine());
                return Math.max(val, 1);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer >= 1:");
            }
        }
    }

    private static Mood promptMood() {
        System.out.println("Enter the Cat's mood: \"SLEEPY\", \"PLAYFUL\", \"HUNGRY\"");
        while (true) {
            try {
                return Mood.valueOf(keyboard.nextLine().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid mood. Try again:");
            }
        }
    }

    private static CType promptCType() {
        System.out.println("Enter the House Cat's type: \"SHORTHAIR\", \"RAGDOLL\", \"SPHINX\", \"SCOTTISH_FOLD\"");
        while (true) {
            try {
                return CType.valueOf(keyboard.nextLine().toUpperCase().replace(" ", "_"));
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid type. Try again:");
            }
        }
    }

    private static DType promptDType() {
        System.out.println("Enter the Domestic Dog's type: \"RETRIEVER\", \"TERRIER\", \"HUSKY\", \"MUTT\"");
        while (true) {
            try {
                return DType.valueOf(keyboard.nextLine().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid type. Try again:");
            }
        }
    }
}
