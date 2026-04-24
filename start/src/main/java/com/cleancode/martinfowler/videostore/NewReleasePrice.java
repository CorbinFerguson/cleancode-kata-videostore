package com.cleancode.martinfowler.videostore;

public class NewReleasePrice implements PriceCode
{
    public double determineAmount (int daysRented) {
        return daysRented * 3;
    }

    public int determineFrequentRenterPoints (int daysRented) {
        if (daysRented > 1)
            return 2;

        return 1;
    }
}