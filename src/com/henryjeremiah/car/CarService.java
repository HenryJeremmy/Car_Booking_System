package com.henryjeremiah.car;

import java.util.UUID;

public class CarService {
    private final CarDao carDao = new CarDao();

    public Car[] getCars() {
        return carDao.getCars();
    }

    public Car getCarById(UUID carId) {
        for (Car car : carDao.getCars()) {
            if (car.getCarId().equals(carId)) {
                return car;
            }
        }
        throw new IllegalArgumentException("car with id: " + carId + " not Found.");
    }
}
