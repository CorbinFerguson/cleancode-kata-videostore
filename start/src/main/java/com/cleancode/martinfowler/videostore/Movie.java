package com.cleancode.martinfowler.videostore;

public class Movie
{
	public static final int CHILDRENS	= 2;
	public static final int REGULAR 	= 0;
	public static final int NEW_RELEASE = 1;
	
	private String title;
	private int priceCode;
	private PriceCode price;
	
	public Movie (String title, int priceCode) {
		this.title = title;
		setPriceCode (priceCode);
	}
	
	public int getPriceCode () {
		return priceCode;
	}
	
	public void setPriceCode (int code) {
		priceCode = code;
		price = createPrice (code);
	}
	
	public String getTitle () {
		return title;
	}
	
	public double determineAmount (int daysRented) {
		return price.determineAmount (daysRented);
	}
	
	public int determineFrequentRenterPoints (int daysRented) {
		return price.determineFrequentRenterPoints (daysRented);
	}
	
	private PriceCode createPrice (int code) {
		switch (code) {
			case REGULAR:
				return new RegularPrice ();
			case NEW_RELEASE:
				return new NewReleasePrice ();
			case CHILDRENS:
				return new ChildrenPrice ();
			default:
				throw new IllegalArgumentException ("Invalid price code: " + code);
		}
	}
}