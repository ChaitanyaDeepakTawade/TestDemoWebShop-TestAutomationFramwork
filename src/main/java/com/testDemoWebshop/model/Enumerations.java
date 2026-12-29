package com.testDemoWebshop.model;

public class Enumerations {
	
	public static enum Gender{
		MALE("Male"),
		FEMALE("Female");
		
		private String displayName;

		Gender(String displayName) {
			this.displayName = displayName;
		}

		public String displayName() {
			return displayName;
		}

		@Override
		public String toString() {
			return displayName;
		}
	}
	
	public static enum SuccessMessage{
		
		REGISTRATION_SUCCESS_MSG("Your registration completed");

		private String displayName;
		SuccessMessage(String displayName) {
			this.displayName = displayName;
		}
		
		public String displayName() {
			return displayName;
		}

		@Override
		public String toString() {
			return displayName;
		}
	}
	
	// Product details saved in TestDataSet for each product name
	public static enum ProductAttribute{
		PRICE,
		OLD_PRICE,
		RATING;
	}
	
	// "Sort by" dropdown: visible text and its value in the page URL
	public static enum SortOption{
		POSITION("Position", "0"),
		NAME_A_TO_Z("Name: A to Z", "5"),
		NAME_Z_TO_A("Name: Z to A", "6"),
		PRICE_LOW_TO_HIGH("Price: Low to High", "10"),
		PRICE_HIGH_TO_LOW("Price: High to Low", "11"),
		CREATED_ON("Created on", "15");
		
		private String displayName;
		private String urlValue;
		
		SortOption(String displayName, String urlValue) {
			this.displayName = displayName;
			this.urlValue = urlValue;
		}
		
		public String displayName() {
			return displayName;
		}
		
		public String urlValue() {
			return urlValue;
		}
		
		@Override
		public String toString() {
			return displayName;
		}
	}
	
	// "Filter by price" links on the Books page
	public static enum PriceFilter{
		UNDER_25("Under 25.00", "-25", 0, 25),
		FROM_25_TO_50("25.00 - 50.00", "25-50", 25, 50),
		OVER_50("Over 50.00", "50-", 50, Double.MAX_VALUE);
		
		private String displayName;
		private String urlValue;
		private double min;
		private double max;
		
		PriceFilter(String displayName, String urlValue, double min, double max) {
			this.displayName = displayName;
			this.urlValue = urlValue;
			this.min = min;
			this.max = max;
		}
		
		public String displayName() {
			return displayName;
		}
		
		public String urlValue() {
			return urlValue;
		}
		
		public boolean includes(double price) {
			return price >= min && price <= max;
		}
		
		@Override
		public String toString() {
			return displayName;
		}
	}

}
