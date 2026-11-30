package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.TransportService;
import domain.Train;

import java.util.Scanner;

public class Main {

    private static final int CAPACITY = 100;
    private static final Scanner scanner = new Scanner(System.in);

    private static TransportService[] services = new TransportService[CAPACITY];
    private static int count = 0;

    public static void main(String[] args) {
        int option;
        do {
            printMenu();
            option = (int) readNumber("Choose an option: ");
            switch (option) {
                case 1 -> createService();
                case 2 -> showAll();
                case 3 -> showById();
                case 4 -> showTotal();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option.");
            }
        } while (option != 5);
    }

    private static void printMenu() {
        System.out.println("\n===== TRANSPORT SERVICES =====");
        System.out.println("1. Create a transport service");
        System.out.println("2. Show all services");
        System.out.println("3. Search service by id");
        System.out.println("4. Show total of all fares");
        System.out.println("5. Exit");
    }

    private static void createService() {
        if (count == services.length) {
            System.out.println("The collection is full.");
            return;
        }
        System.out.println("Type: 1. Taxi  2. Bus  3. Train  4. Airplane  5. Boat");
        int type = (int) readNumber("Choose the type: ");
        if (type < 1 || type > 5) {
            System.out.println("Invalid type.");
            return;
        }

        System.out.print("Id: ");
        String id = scanner.nextLine().trim();
        if (find(id) != null) {
            System.out.println("A service with that id already exists.");
            return;
        }

        try {
            TransportService service;
            switch (type) {
                case 1 -> service = new Taxi(id,
                        readNumber("Base fare: "),
                        readNumber("Distance (km): "),
                        readNumber("Rate per km: "));
                case 2 -> service = new Bus(id,
                        readNumber("Fare per passenger: "),
                        (int) readNumber("Passengers: "));
                case 3 -> service = new Train(id,
                        readNumber("Distance (km): "),
                        readNumber("Rate per km: "),
                        readNumber("Fixed charge: "));
                case 4 -> service = new Airplane(id,
                        readNumber("Base fare: "),
                        readNumber("Baggage weight (kg): "),
                        readNumber("Rate per kg: "));
                default -> service = new Boat(id,
                        readNumber("Base fare: "),
                        readNumber("Distance (km): "),
                        readNumber("Rate per km: "),
                        readNumber("Boarding charge: "));
            }
            services[count++] = service;
            System.out.println("Service created successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showAll() {
        if (count == 0) {
            System.out.println("There are no services stored.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(services[i]); // polymorphic call
        }
    }

    private static void showById() {
        System.out.print("Id to search: ");
        TransportService service = find(scanner.nextLine().trim());
        System.out.println(service != null ? service : "No service found with that id.");
    }

    private static void showTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += services[i].calculateFare(); // polymorphic call
        }
        System.out.printf("Total fares: %.2f%n", total);
    }

    private static TransportService find(String id) {
        for (int i = 0; i < count; i++) {
            if (services[i].getId().equalsIgnoreCase(id)) {
                return services[i];
            }
        }
        return null;
    }

    private static double readNumber(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
