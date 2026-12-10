package com.henryjeremiah.car;

import java.math.BigDecimal;
import java.util.UUID;

public class CarDao {
    private  static  final Car[] cars;
    static {
        cars = new Car[]{
                new Car(UUID.fromString("70c90c9e-d7e4-4013-9b04-17577e45aa76"),
                        new BigDecimal("15.0"), Brand.AUDI, "YF51BBM", true),
                new Car(UUID.fromString("3fff398b-8506-4c0c-ad9c-f15f3222b037"), new BigDecimal( "18.0"),
                        Brand.TOYOTA, "MK11KBM", false),
                new Car(UUID.fromString("e8ad6f27-f723-49a1-aad4-35bc16f3a83d"), new BigDecimal( "12.0"),
                        Brand.TESLA, "FF51BBM", true),
                new Car(UUID.fromString("8aebb850-b2ee-4778-adb2-4610c0f968af"), new BigDecimal( "19.0"),
                        Brand.MERCEDES, "ME01CBM", false)
        };
    }

    public Car[] getCars(){
        return cars;
    }


}
