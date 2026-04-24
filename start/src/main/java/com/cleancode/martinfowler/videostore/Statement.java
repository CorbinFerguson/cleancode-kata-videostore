package com.cleancode.martinfowler.videostore;

import java.util.ArrayList;
import java.util.List;

public class Statement
{
    private String customerName;
    private List<Rental> rentals = new ArrayList<> ();
    private double totalAmount;
    private int frequentRenterPoints;

    public Statement (String customerName, List<Rental> rentals) {
        this.customerName = customerName;
        this.rentals.addAll (rentals);
    }

    public String generate () {
        clearTotals ();
        StringBuilder result = new StringBuilder ();

        result.append (createHeader ());
        appendRentalLines (result);
        result.append (createFooter ());

        return result.toString ();
    }

    private void clearTotals () {
        totalAmount = 0;
        frequentRenterPoints = 0;
    }

    private String createHeader () {
        return "Rental Record for " + customerName + "\n";
    }

    private void appendRentalLines (StringBuilder result) {
        for (Rental rental : rentals)
            result.append (createRentalLine (rental));
    }

    private String createRentalLine (Rental rental) {
        double rentalAmount = rental.determineAmount ();

        frequentRenterPoints += rental.determineFrequentRenterPoints ();
        totalAmount += rentalAmount;

        return formatRentalLine (rental, rentalAmount);
    }

    private String formatRentalLine (Rental rental, double rentalAmount) {
        return "\t" + rental.getTitle () + "\t"
                + String.valueOf (rentalAmount) + "\n";
    }

    private String createFooter () {
        String result = "You owed " + String.valueOf (totalAmount) + "\n";
        result += "You earned " + String.valueOf (frequentRenterPoints) + " frequent renter points\n";

        return result;
    }
}