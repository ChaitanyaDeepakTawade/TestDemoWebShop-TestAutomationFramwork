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

}
