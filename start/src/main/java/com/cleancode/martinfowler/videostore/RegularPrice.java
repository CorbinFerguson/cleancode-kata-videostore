package com.cleancode.martinfowler.videostore;

public class RegularPrice implements PriceCode
{
    public double determineAmount (int daysRented) {
        double amount = 2;

        if (daysRented > 2)
            amount += (daysRented - 2) * 1.5;

        return amount;
    }

    public int determineFrequentRenterPoints (int daysRented) {
        return 1;
    }
}