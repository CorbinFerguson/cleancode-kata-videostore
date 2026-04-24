package com.cleancode.martinfowler.videostore;

public class ChildrenPrice implements PriceCode
{
    public double determineAmount (int daysRented) {
        double amount = 1.5;

        if (daysRented > 3)
            amount += (daysRented - 3) * 1.5;

        return amount;
    }

    public int determineFrequentRenterPoints (int daysRented) {
        return 1;
    }
}