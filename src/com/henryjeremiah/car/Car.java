package com.henryjeremiah.car;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Car {
    private UUID carId;
    private BigDecimal rentalPricePerDay;
    private Brand brand;
    private  String regNumber;
    private boolean isElectric;

    public Car(UUID carId, BigDecimal rentalPricePerDay, Brand brand, String regNumber, boolean isElectric) {
        this.carId = carId;
        this.rentalPricePerDay = rentalPricePerDay;
        this.brand = brand;
        this.regNumber = regNumber;
        this.isElectric = isElectric;
    }

    public UUID getCarId() {
        return carId;
    }

    public void setCarId(UUID carId) {
        this.carId = carId;
    }

    public BigDecimal getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(BigDecimal rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public void setElectric(boolean electric) {
        isElectric = electric;
    }

    @Override
    public String toString() {
        return "Car{" +
                "carId=" + carId +
                ", rentalPricePerDay=" + rentalPricePerDay +
                ", brand=" + brand +
                ", regNumber='" + regNumber + '\'' +
                ", isElectric=" + isElectric +
                '}' ;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return isElectric == car.isElectric && Objects.equals(carId, car.carId) && Objects.equals(rentalPricePerDay, car.rentalPricePerDay) && brand == car.brand && Objects.equals(regNumber, car.regNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(carId, rentalPricePerDay, brand, regNumber, isElectric);
    }
}
