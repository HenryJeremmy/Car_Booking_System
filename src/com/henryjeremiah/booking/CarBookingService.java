package com.henryjeremiah.booking;

import com.henryjeremiah.car.Car;
import com.henryjeremiah.car.CarService;
import com.henryjeremiah.user.User;
import com.henryjeremiah.user.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class CarBookingService {
    private final CarBookingDao carBookingDao = new CarBookingDao();
    private final UserService userService = new UserService();
    private final CarService carService = new CarService();

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {

        User user = userService.getUserById(userId);
        Car car = carService.getCarById(carId);

        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Car booking cannot be in the past");
        }
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }

        // reject the booking if the car is already booked
        if (isCarBooked(carId)) {
            throw new IllegalArgumentException("Car " + carId + " is already booked.");
        }

        long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal totalPrice = car.getRentalPricePerDay().multiply(BigDecimal.valueOf(numberOfDays));

        CarBooking carBooking = new CarBooking(UUID.randomUUID(), user, car, BookingStatus.ACTIVE, totalPrice, startDate, endDate, LocalDateTime.now());

        carBookingDao.saveBooking(carBooking);

        return carBooking;

    }

    // view all bookings
    public CarBooking[] getAllBookings() {
        return carBookingDao.getBookings();
    }

    // view all user booked cars
    public CarBooking[] getUserBookings(UUID userId) {
        int count = 0;
        for (CarBooking booking : getAllBookings()) {
            if (booking != null && booking.getUser().getUserId().equals(userId)) {
                count++;
            }
        }
        CarBooking[] userBookings = new CarBooking[count];
        int index = 0;
        for (CarBooking booking : getAllBookings()) {
            if (booking != null && booking.getUser().getUserId().equals(userId)) {
                userBookings[index] = booking;
                index++;

            }
        }
        return userBookings;
    }

    // A car is booked if it has an ACTIVE booking
    private boolean isCarBooked(UUID carId) {
        for (CarBooking booking : getAllBookings()) {
            if (booking != null && booking.getCar().getCarId().equals(carId) && booking.getStatus() == BookingStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    // view available cars
    public Car[] getAvailableCars() {
        int count = 0;
        for (Car car : carService.getCars()) {
            if (!isCarBooked(car.getCarId())) {
                count++;
            }
        }

        Car[] availableCars = new Car[count];
        int index = 0;
        for (Car car : carService.getCars()) {
            if (!isCarBooked(car.getCarId())) {
                availableCars[index] = car;
                index++;
            }
        }
        return availableCars;
    }

    public Car[] getAvailableElectricCars() {
        int count = 0;
        for (Car car : getAvailableCars()) {
            if (car.isElectric()) {
                count++;
            }
        }

        Car[] availableElectricCars = new Car[count];
        int index = 0;
        for (Car car : getAvailableCars()) {
            if (car.isElectric()) {
                availableElectricCars[index] = car;
                index++;
            }
        }
        return availableElectricCars;
    }

    public void deleteBooking(UUID bookingId) {
        boolean deleted = carBookingDao.deleteBooking(bookingId);
        if (!deleted) {
            throw new IllegalArgumentException("Booking with id: " + bookingId + " not found");
        }

    }


}
