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

        CarBooking[] bookings = carBookingDao.getBookings();
        for (CarBooking booking : bookings) {
            if (booking != null && booking.getCar().getCarId().equals(carId)
                    && booking.getStatus() == BookingStatus.ACTIVE){

                throw new IllegalArgumentException("Car " + carId + " is already booked.");
            }
        }

        long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal totalPrice = car.getRentalPricePerDay().multiply(BigDecimal.valueOf(numberOfDays));

        CarBooking carBooking = new CarBooking(UUID.randomUUID(), user, car, BookingStatus.ACTIVE,
                totalPrice, startDate, endDate, LocalDateTime.now());

        carBookingDao.saveBooking(carBooking);

        return carBooking;




    }
}
