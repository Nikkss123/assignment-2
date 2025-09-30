package ASSIGNMENT2;


	import ASSIGNMENT2.CapitalString;

	public class Person {
	    private String name;
	    private String city;

	    // Constructor
	    public Person(String name, String city) {
	        this.name = name;
	        this.city = city;
	    }

	    // Display method using CapitalString class
	    public void display() {
	        CapitalString cs = new CapitalString();
	        String capName = cs.capitalizeFirstLetter(name);
	        System.out.println("Name: " + capName);
	        System.out.println("City: " + city);
	    }
	}


