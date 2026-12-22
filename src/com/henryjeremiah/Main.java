package com.henryjeremiah;

import com.henryjeremiah.booking.CarBooking;
import com.henryjeremiah.booking.CarBookingService;
import com.henryjeremiah.car.Car;
import com.henryjeremiah.user.User;
import com.henryjeremiah.user.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
                case "1" -> {
                    try {
                        for (User user : userService.getUsers()) {
                            System.out.println(user);
                        }
                        System.out.print("Enter user id: ");
                        UUID userId = UUID.fromString(scanner.nextLine());

                        for (Car car : carBookingService.getAvailableCars()) {
                            System.out.println(car);
                        }
                        System.out.print("Enter car id: ");
                        UUID carId = UUID.fromString(scanner.nextLine());

                        System.out.print("Enter start date (yyyy-MM-dd): ");
                        LocalDate startDate = LocalDate.parse(scanner.nextLine());

                        System.out.print("Enter end date (yyyy-MM-dd): ");
                        LocalDate endDate = LocalDate.parse(scanner.nextLine());

                        CarBooking booking = carBookingService.bookCar(userId, carId, startDate, endDate);
                        System.out.println("Booked! Booking id: " + booking.getBookingId() + ", total price: "
                                + booking.getPrice());


                    } catch (IllegalArgumentException | DateTimeParseException | IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case "2" -> {
                    for (CarBooking booking : carBookingService.getAllBookings()) {
                        if (booking != null) {
                            System.out.println(" View All Bookings");
                        }
                    }
                    System.out.print("Enter booking id: ");
                    try {
                        UUID bookingId = UUID.fromString(scanner.nextLine());

                        carBookingService.deleteBooking(bookingId);

                        System.out.println("Booking " + bookingId + " deleted");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> {
                    // 1. show the users so the admin can copy an id
                    for (User user : userService.getUsers()) {
                        System.out.println(user);
                    }
                    // 2–4. ask, read, convert
                    System.out.print("Enter user id: ");
                    try {
                        UUID userId = UUID.fromString(scanner.nextLine());

                        // 5. get and print that user's bookings
                        CarBooking[] userBookings = carBookingService.getUserBookings(userId);
                        if (userBookings.length == 0) {
                            System.out.println("No bookings for this user");
                        }
                        for (CarBooking booking : userBookings) {
                            System.out.println(booking);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "4" -> {
                    int count = 0;
                    for (CarBooking booking : carBookingService.getAllBookings()) {
                        if (booking != null) {

                            System.out.println(" View All Bookings");
                            count++;
                        }
                    }
                    if (count == 0) {
                        System.out.println("No bookings found");
                    }
                }
                case "5" -> {
                    for (Car car : carBookingService.getAvailableCars()) {

                        System.out.println(car);
                    }
                }
                case "6" -> {
                    for (Car car : carBookingService.getAvailableElectricCars()) {

                        System.out.println(car);
                    }
                }
                case "7" -> {
                    for (User user : userService.getUsers()) {

                        System.out.println(user);
                    }
                }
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
