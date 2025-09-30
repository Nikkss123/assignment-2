package ASSIGNMENT2;


	import ASSIGNMENT2.Fibonacci;
	import ASSIGNMENT2.Cube;
	import ASSIGNMENT2.Square;

	import java.util.Scanner;

	public class SeriesMain {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter number of terms (n): ");
	        int n = scanner.nextInt();

	        // Create objects of each series class
	        Fibonacci fib = new Fibonacci();
	        Cube cube = new Cube();
	        Square square = new Square();

	        // Generate series
	        fib.generate(n);
	        cube.generate(n);
	        square.generate(n);

	        scanner.close();
	    }
	}


