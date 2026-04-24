package com.cleancode.martinfowler.videostore;

public interface PriceCode
{
    double determineAmount (int daysRented);
    int determineFrequentRenterPoints (int daysRented);
}