package com.henryjeremiah;

import com.henryjeremiah.booking.CarBookingService;
import com.henryjeremiah.car.Car;

import java.time.LocalDate;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        CarBookingService carBookingService = new CarBookingService();

        UUID john = UUID.fromString("8ca51d2b-aaaf-4bf2-834a-e02964e10fc3");
        UUID audi = UUID.fromString("70c90c9e-d7e4-4013-9b04-17577e45aa76"); // electric

        System.out.println("--- BEFORE booking ---");
        printCars("Available cars", carBookingService.getAvailableCars());
        printCars("Available electric cars", carBookingService.getAvailableElectricCars());

        carBookingService.bookCar(john, audi, LocalDate.now().plusDays(1), LocalDate.now().plusDays(3));
        System.out.println("\n>>> Booked the Audi\n");

        System.out.println("--- AFTER booking ---");
        printCars("Available cars", carBookingService.getAvailableCars());
        printCars("Available electric cars", carBookingService.getAvailableElectricCars());
    }

    private static void printCars(String title, Car[] cars) {
        System.out.println(title + " (" + cars.length + "):");
        for (Car car : cars) {
            System.out.println("  " + car.getBrand() + " " + car.getRegNumber()
                    + " electric=" + car.isElectric());
        }
    }
}


//package com.henryjeremiah;
//
//import com.henryjeremiah.booking.CarBooking;
//import com.henryjeremiah.booking.CarBookingService;
//
//import java.time.LocalDate;
//import java.util.UUID;
//
//public class Main {
//    public static void main(String[] args) {
//        CarBookingService carBookingService = new CarBookingService();
//
//        UUID john = UUID.fromString("8ca51d2b-aaaf-4bf2-834a-e02964e10fc3");
//        UUID audi = UUID.fromString("70c90c9e-d7e4-4013-9b04-17577e45aa76"); // £15.0 per day
//        UUID kia  = UUID.fromString("3fff398b-8506-4c0c-ad9c-f15f3222b037"); // £18.0 per day
//
//        LocalDate tomorrow = LocalDate.now().plusDays(1);
//        LocalDate in3Days  = LocalDate.now().plusDays(3);
//
//        // TEST 1: a valid booking works, and the price = price per day × days
//        System.out.println("--- TEST 1: valid booking ---");
//        CarBooking booking = carBookingService.bookCar(john, audi, tomorrow, in3Days);
//        System.out.println(booking);
//        System.out.println("Price: " + booking.getPrice() + " (expected 30.0 = 15.0 × 2 days)");
//
//        // TEST 2: booking the same car again is rejected (the rule that catches everyone)
//        System.out.println("\n--- TEST 2: car already booked ---");
//        try {
//            carBookingService.bookCar(john, audi, tomorrow, in3Days);
//            System.out.println("FAIL: double booking was allowed");
//        } catch (IllegalArgumentException e) {
//            System.out.println("PASS: " + e.getMessage());
//        }
//
//        // TEST 3: a different car can still be booked
//        System.out.println("\n--- TEST 3: different car ---");
//        CarBooking kiaBooking = carBookingService.bookCar(john, kia, tomorrow, in3Days);
//        System.out.println("PASS: booked " + kiaBooking.getCar().getBrand()
//                + " for " + kiaBooking.getPrice() + " (expected 36.0)");
//
//        // TEST 4: a start date in the past is rejected
//        System.out.println("\n--- TEST 4: start date in the past ---");
//        try {
//            carBookingService.bookCar(john, kia, LocalDate.now().minusDays(1), in3Days);
//            System.out.println("FAIL: past date was allowed");
//        } catch (IllegalArgumentException e) {
//            System.out.println("PASS: " + e.getMessage());
//        }
//
//        // TEST 5: end date before start date is rejected
//        System.out.println("\n--- TEST 5: end before start ---");
//        try {
//            carBookingService.bookCar(john, kia, in3Days, tomorrow);
//            System.out.println("FAIL: end before start was allowed");
//        } catch (IllegalArgumentException e) {
//            System.out.println("PASS: " + e.getMessage());
//        }
//
//        // TEST 6: an unknown user is rejected
//        System.out.println("\n--- TEST 6: unknown user ---");
//        try {
//            carBookingService.bookCar(UUID.randomUUID(), audi, tomorrow, in3Days);
//            System.out.println("FAIL: unknown user was allowed");
//        } catch (IllegalArgumentException e) {
//            System.out.println("PASS: " + e.getMessage());
//        }
//
//        // TEST 7: an unknown car is rejected
//        System.out.println("\n--- TEST 7: unknown car ---");
//        try {
//            carBookingService.bookCar(john, UUID.randomUUID(), tomorrow, in3Days);
//            System.out.println("FAIL: unknown car was allowed");
//        } catch (IllegalArgumentException e) {
//            System.out.println("PASS: " + e.getMessage());
//        }
//    }
//}