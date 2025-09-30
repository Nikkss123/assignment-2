package ASSIGNMENT2;


	import java.util.Scanner;

	// Base class
	class Employee {
	    protected int id;
	    protected String name;
	    protected double salary;

	    // Default constructor
	    public Employee() {
	        this.id = 0;
	        this.name = "";
	        this.salary = 0.0;
	    }

	    // Method to accept employee details
	    public void accept(Scanner sc) {
	        System.out.print("Enter ID: ");
	        id = sc.nextInt();
	        sc.nextLine(); // Consume newline
	        System.out.print("Enter Name: ");
	        name = sc.nextLine();
	        System.out.print("Enter Salary: ");
	        salary = sc.nextDouble();
	    }

	    // Method to display employee details
	    public void display() {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	    }
	}

	// Subclass
	class Manager extends Employee {
	    private double bonus;

	    // Default constructor
	    public Manager() {
	        super();
	        this.bonus = 0.0;
	    }

	    // Accept method (overrides Employee)
	    @Override
	    public void accept(Scanner sc) {
	        super.accept(sc);
	        System.out.print("Enter Bonus: ");
	        bonus = sc.nextDouble();
	    }

	    // Display method (overrides Employee)
	    @Override
	    public void display() {
	        super.display();
	        System.out.println("Bonus: " + bonus);
	        System.out.println("Total Salary: " + (salary + bonus));
	        System.out.println("----------------------------");
	    }

	    // Getter for total salary
	    public double getTotalSalary() {
	        return salary + bonus;
	    }
	}

	// Main class
	public class ManagerTest {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of managers: ");
	        int n = sc.nextInt();

	        Manager[] managers = new Manager[n];

	        // Accepting data
	        for (int i = 0; i < n; i++) {
	            System.out.println("\nEnter details for Manager " + (i + 1) + ":");
	            managers[i] = new Manager();
	            managers[i].accept(sc);
	        }

	        // Finding manager with max total salary
	        Manager maxManager = managers[0];
	        for (int i = 1; i < n; i++) {
	            if (managers[i].getTotalSalary() > maxManager.getTotalSalary()) {
	                maxManager = managers[i];
	            }
	        }

	        // Displaying all managers
	        System.out.println("\nAll Manager Details:");
	        for (Manager m : managers) {
	            m.display();
	        }

	        // Displaying manager with highest total salary
	        System.out.println("\nManager with Highest Total Salary:");
	        maxManager.display();

	        sc.close();
	    }
	}


