package com.henryjeremiah;

import com.henryjeremiah.booking.BookingStatus;
import com.henryjeremiah.booking.BookingStatus;
import com.henryjeremiah.booking.CarBooking;
import com.henryjeremiah.booking.CarBookingDao;
import com.henryjeremiah.car.Car;
import com.henryjeremiah.car.CarDao;
import com.henryjeremiah.user.User;
import com.henryjeremiah.user.UserDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import java.util.UUID;

public class Main {
        public static void main(String[] args) {
            System.out.println("Car Booking System");

            UserDao userDao = new UserDao();
            CarDao carDao = new CarDao();
            CarBookingDao carBookingDao = new CarBookingDao();

            User user = userDao.getUsers()[0];
            Car car = carDao.getCars()[0];

            // TEST 1: save one booking
//

            // TEST 2: fill the remaining 3 slots
//            System.out.println("\n--- TEST 2: fill all 4 slots ---");
//            carBookingDao.saveBooking(createBooking(user, car));
//            carBookingDao.saveBooking(createBooking(user, car));
//            carBookingDao.saveBooking(createBooking(user, car));
//            printBookings(carBookingDao);

            // TEST 3: a 5th save should throw
//            System.out.println("\n--- TEST 3: save when full ---");
//            try {
//                carBookingDao.saveBooking(createBooking(user, car));
//                System.out.println("FAIL: expected an exception, but the save succeeded");
//            } catch (IllegalStateException e) {
//                System.out.println("PASS: " + e.getMessage());
//            }

            // TEST 4
            System.out.println("\n--- TEST 4: delete ---");

            // Save two bookings, keeping a reference to the first so we know its id
            CarBooking first = createBooking(user, car);
            carBookingDao.saveBooking(first);
            carBookingDao.saveBooking(createBooking(user, car));
            System.out.println("After saving two bookings:");
            printBookings(carBookingDao);

            // Delete the first booking: expect true, and slot 0 becomes null
            boolean deleted = carBookingDao.deleteBooking(first.getBookingId());
            System.out.println("\nDeleted first: " + deleted);
            printBookings(carBookingDao);

            // Delete the same id again: expect false, it's already gone
            boolean deletedAgain = carBookingDao.deleteBooking(first.getBookingId());
            System.out.println("\nDeleted again: " + deletedAgain);

            // Save a new booking: expect it to reuse slot 0
            CarBooking third = createBooking(user, car);
            carBookingDao.saveBooking(third);
            System.out.println("\nAfter saving a new booking:");
            printBookings(carBookingDao);

            // Simple pass/fail checks
            System.out.println("\n--- RESULTS ---");
            System.out.println(deleted ? "PASS: first delete returned true" : "FAIL: first delete returned false");
            System.out.println(!deletedAgain ? "PASS: second delete returned false" : "FAIL: second delete returned true");
            System.out.println(carBookingDao.getBookings()[0] == third
                    ? "PASS: new booking reused slot 0"
                    : "FAIL: new booking did not go into slot 0");
        }

    // Builds a test booking with a new random id each time
    private static CarBooking createBooking(User user, Car car) {
        return new CarBooking(
                UUID.randomUUID(),
                user,
                car,
                BookingStatus.ACTIVE,
                new BigDecimal("30.0"),
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 3),
                LocalDateTime.now()
        );
    }

    // Prints every slot, including empty ones, so you can see the array
    private static void printBookings(CarBookingDao carBookingDao) {
        CarBooking[] bookings = carBookingDao.getBookings();
        for (int i = 0; i < bookings.length; i++) {
            System.out.println("slot " + i + ": " + bookings[i]);
        }


        }

    public class UserService {


    }
}
