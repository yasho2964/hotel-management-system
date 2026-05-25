package com.hotel.dao;
public class BillCalculator {
    public double calculateTotal(double roomPrice,
                                 int days) {
        return roomPrice * days;
    }
}
