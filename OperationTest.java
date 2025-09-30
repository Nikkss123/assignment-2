package ASSIGNMENT2;


	interface Operation {
	    double PI = 3.142;

	    void area();
	    void volume();
	}

	// Circle class implementing Operation
	class Circle implements Operation {
	    protected double radius;

	    // Constructor
	    public Circle(double radius) {
	        this.radius = radius;
	    }

	    // Implement area for circle
	    public void area() {
	        double area = PI * radius * radius;
	        System.out.println("Circle Area: " + area);
	    }

	    // Implement volume for circle (not applicable, show 0 or N/A)
	    public void volume() {
	        System.out.println("Circle Volume: N/A (or 0.0)");
	    }
	}

	// Cylinder class implementing Operation
	class Cylinder implements Operation {
	    private double radius;
	    private double height;

	    // Constructor
	    public Cylinder(double radius, double height) {
	        this.radius = radius;
	        this.height = height;
	    }

	    // Implement area for cylinder (surface area)
	    public void area() {
	        double surfaceArea = 2 * PI * radius * (radius + height);
	        System.out.println("Cylinder Surface Area: " + surfaceArea);
	    }

	    // Implement volume for cylinder
	    public void volume() {
	        double volume = PI * radius * radius * height;
	        System.out.println("Cylinder Volume: " + volume);
	    }
	}

	// Main class to test
	public class OperationTest {
	    public static void main(String[] args) {
	        // Create Circle
	        Circle circle = new Circle(5.0);
	        System.out.println("=== Circle ===");
	        circle.area();
	        circle.volume();

	        // Create Cylinder
	        Cylinder cylinder = new Cylinder(3.0, 7.0);
	        System.out.println("\n=== Cylinder ===");
	        cylinder.area();
	        cylinder.volume();
	    }
	}


