package ASSIGNMENT2;


	import java.util.Scanner;

	// Abstract class Staff
	abstract class Staff {
	    protected String name;
	    protected String address;

	    // Constructor
	    public Staff(String name, String address) {
	        this.name = name;
	        this.address = address;
	    }

	    // Abstract method
	    public abstract double calculateSalary();

	    // Display basic details
	    public void displayBasic() {
	        System.out.println("Name: " + name);
	        System.out.println("Address: " + address);
	    }
	}

	// FullTimeStaff class
	class FullTimeStaff extends Staff {
	    private String department;
	    private double salary;
	    private double hra;
	    private double da;

	    public FullTimeStaff(String name, String address, String department, double salary) {
	        super(name, address);
	        this.department = department;
	        this.salary = salary;
	        this.hra = 0.08 * salary;
	        this.da = 0.05 * salary;
	    }

	    @Override
	    public double calculateSalary() {
	        return salary + hra + da;
	    }

	    public void display() {
	        displayBasic();
	        System.out.println("Department: " + department);
	        System.out.println("Base Salary: " + salary);
	        System.out.println("HRA: " + hra);
	        System.out.println("DA: " + da);
	        System.out.println("Total Salary: " + calculateSalary());
	        System.out.println("-----------------------------------");
	    }
	}

	// PartTimeStaff class
	class PartTimeStaff extends Staff {
	    private int numberOfHours;
	    private double ratePerHour;

	    public PartTimeStaff(String name, String address, int numberOfHours, double ratePerHour) {
	        super(name, address);
	        this.numberOfHours = numberOfHours;
	        this.ratePerHour = ratePerHour;
	    }

	    @Override
	    public double calculateSalary() {
	        return numberOfHours * ratePerHour;
	    }

	    public void display() {
	        displayBasic();
	        System.out.println("Number of Hours: " + numberOfHours);
	        System.out.println("Rate per Hour: " + ratePerHour);
	        System.out.println("Total Salary: " + calculateSalary());
	        System.out.println("-----------------------------------");
	    }
	}

	// Main class
	public class StaffTest {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of staff members: ");
	        int n = sc.nextInt();
	        sc.nextLine(); // consume newline

	        Staff[] staffArray = new Staff[n];

	        // Accept details
	        for (int i = 0; i < n; i++) {
	            System.out.println("\nEnter details for Staff #" + (i + 1));
	            System.out.print("Is the staff Full-Time or Part-Time? (full/part): ");
	            String type = sc.nextLine().toLowerCase();

	            System.out.print("Enter name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter address: ");
	            String address = sc.nextLine();

	            if (type.equals("full")) {
	                System.out.print("Enter department: ");
	                String dept = sc.nextLine();
	                System.out.print("Enter base salary: ");
	                double salary = sc.nextDouble();
	                sc.nextLine(); // consume newline
	                staffArray[i] = new FullTimeStaff(name, address, dept, salary);
	            } else if (type.equals("part")) {
	                System.out.print("Enter number of hours: ");
	                int hours = sc.nextInt();
	                System.out.print("Enter rate per hour: ");
	                double rate = sc.nextDouble();
	                sc.nextLine(); // consume newline
	                staffArray[i] = new PartTimeStaff(name, address, hours, rate);
	            } else {
	                System.out.println("Invalid type. Skipping this entry.");
	                i--; // retry current index
	            }
	        }

	        // Display FullTimeStaff
	        System.out.println("\n======= Full-Time Staff Details =======");
	        for (Staff s : staffArray) {
	            if (s instanceof FullTimeStaff) {
	                ((FullTimeStaff) s).display();
	            }
	        }

	        // Display PartTimeStaff
	        System.out.println("\n======= Part-Time Staff Details =======");
	        for (Staff s : staffArray) {
	            if (s instanceof PartTimeStaff) {
	                ((PartTimeStaff) s).display();
	            }
	        }

	        sc.close();
	    }
	
}
