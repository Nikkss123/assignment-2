package ASSIGNMENT2;


	public class CapitalString {
	    // Method to capitalize first letter of string
	    public String capitalizeFirstLetter(String str) {
	        if (str == null || str.isEmpty())
	            return str;
	        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
	    }
	}


