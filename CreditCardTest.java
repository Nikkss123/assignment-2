package ASSIGNMENT2;


	import java.util.Scanner;

	// Interface definition
	interface CreditCardInterface {
	    void viewCreditAmount();
	    void useCard(double amount);
	    void payCredit(double amount);
	    void increaseLimit(double amount);
	}

	// SilverCardCustomer class
	class SilverCardCustomer implements CreditCardInterface {
	    protected String name;
	    protected String cardNumber;
	    protected double creditAmount;
	    protected double creditLimit;

	    public SilverCardCustomer(String name, String cardNumber) {
	        this.name = name;
	        if (cardNumber.length() == 16 && cardNumber.matches("\\d+")) {
	            this.cardNumber = cardNumber;
	        } else {
	            throw new IllegalArgumentException("Card number must be 16 digits.");
	        }
	        this.creditAmount = 0;
	        this.creditLimit = 50000;
	    }

	    public void viewCreditAmount() {
	        System.out.println(name + " has used ₹" + creditAmount + " of credit.");
	    }

	    public void useCard(double amount) {
	        if (creditAmount + amount <= creditLimit) {
	            creditAmount += amount;
	            System.out.println("Transaction approved. Used ₹" + amount + ". Current credit used: ₹" + creditAmount);
	        } else {
	            System.out.println("Transaction failed. Credit limit exceeded.");
	        }
	    }

	    public void payCredit(double amount) {
	        if (amount <= creditAmount) {
	            creditAmount -= amount;
	            System.out.println("Payment successful. Paid ₹" + amount + ". Remaining credit: ₹" + creditAmount);
	        } else {
	            System.out.println("Payment failed. You tried to pay more than you owe.");
	        }
	    }

	    public void increaseLimit(double amount) {
	        System.out.println("Silver cardholders cannot increase credit limit.");
	    }
	}

	// GoldCardCustomer class
	class GoldCardCustomer extends SilverCardCustomer {
	    private int increaseCount = 0;

	    public GoldCardCustomer(String name, String cardNumber) {
	        super(name, cardNumber);
	        this.creditLimit = 100000;
	    }

	    @Override
	    public void increaseLimit(double amount) {
	        if (increaseCount < 3 && amount <= 5000) {
	            creditLimit += amount;
	            increaseCount++;
	            System.out.println("Credit limit increased by ₹" + amount + ". New limit: ₹" + creditLimit);
	        } else {
	            System.out.println("Increase limit failed. Either limit exceeded ₹5000 or maximum increases (3) reached.");
	        }
	    }

	    @Override
	    public void viewCreditAmount() {
	        System.out.println("GOLD Customer " + name + " has used ₹" + creditAmount + " of credit.");
	    }
	}

	// Main class
	public class CreditCardTest {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Create Silver card customer
	        System.out.println("Enter Silver Card Customer details:");
	        System.out.print("Name: ");
	        String sName = sc.nextLine();
	        System.out.print("Card Number (16 digits): ");
	        String sCard = sc.nextLine();

	        SilverCardCustomer silver = new SilverCardCustomer(sName, sCard);

	        // Silver card transactions
	        System.out.println("\n--- Silver Card Transactions ---");
	        silver.useCard(20000);
	        silver.useCard(35000); // exceeds limit
	        silver.viewCreditAmount();
	        silver.payCredit(5000);
	        silver.increaseLimit(2000); // not allowed

	        // Create Gold card customer
	        System.out.println("\nEnter Gold Card Customer details:");
	        System.out.print("Name: ");
	        String gName = sc.nextLine();
	        System.out.print("Card Number (16 digits): ");
	        String gCard = sc.nextLine();

	        GoldCardCustomer gold = new GoldCardCustomer(gName, gCard);

	        // Gold card transactions
	        System.out.println("\n--- Gold Card Transactions ---");
	        gold.useCard(50000);
	        gold.viewCreditAmount();
	        gold.payCredit(10000);
	        gold.increaseLimit(4000); // 1st time
	        gold.increaseLimit(5000); // 2nd time
	        gold.increaseLimit(6000); // exceeds per-call limit
	        gold.increaseLimit(3000); // 3rd time
	        gold.increaseLimit(1000); // exceeds count
	        gold.viewCreditAmount();

	        sc.close();
	    }
	}


