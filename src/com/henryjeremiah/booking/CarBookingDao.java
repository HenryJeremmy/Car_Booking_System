package com.henryjeremiah.booking;

import com.henryjeremiah.user.User;

import java.util.UUID;

public class CarBookingDao {
    private static final CarBooking[] bookings;

    static {
        bookings = new CarBooking[4];
    }

    public CarBooking[] getBookings() {
        return bookings;
    }

    public void saveBooking(CarBooking booking) {
        for (int i = 0; i < bookings.length; i++) {
            if (bookings[i] == null) {
                bookings[i] = booking;
                return;
            }
        }
        throw new IllegalStateException("Cannot save bookings: storage is full");

    }

    public boolean deleteBooking(UUID bookingId) {
        for (int i = 0; i < bookings.length; i++) {
            if (bookings[i] != null && bookings[i].getBookingId().equals(bookingId)) {
                bookings[i] = null;
                return true;

            }
        }
        return false;
    }
}
