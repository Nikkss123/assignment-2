package ASSIGNMENT2;

public class Fibonacci {
	


	    public void generate(int n) {
	        int a = 0, b = 1, c;
	        System.out.print("Fibonacci Series: ");
	        for (int i = 0; i < n; i++) {
	            System.out.print(a + " ");
	            c = a + b;
	            a = b;
	            b = c;
	        }
	        System.out.println();
	    }
	}


