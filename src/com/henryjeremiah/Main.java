package com.henryjeremiah;

import com.henryjeremiah.booking.CarBookingService;
import com.henryjeremiah.car.Car;
import com.henryjeremiah.user.UserService;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        CarBookingService carBookingService = new CarBookingService();
        Scanner scanner = new Scanner(System.in);


        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> System.out.println("TODO: Book a Car");
                case "2" -> System.out.println("TODO: Delete Booking");
                case "3" -> System.out.println("TODO: View All User Booked Cars");
                case "4" -> System.out.println("TODO: View All Bookings");
                case "5" -> System.out.println("TODO: View Available Cars");
                case "6" -> System.out.println("TODO: View Available Electric Cars");
                case "7" -> System.out.println("TODO: View All Users");
                case "8" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option, please choose 1 - 8");

            }

        }
    }

    private static void printMenu() {
        System.out.println("\n1 - Book Car");
        System.out.println("2 - Delete Booking");
        System.out.println("3 - View All User Booked Cars");
        System.out.println("4 - View All Bookings");
        System.out.println("5 - View Available Cars");
        System.out.println("6 - View Available Electric Cars");
        System.out.println("7 - View All Users");
        System.out.println("8 - Exit");

    }


}
