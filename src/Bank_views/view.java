package Bank_views;

import java.util.Scanner;

public class view {
	private Scanner sc = new Scanner(System.in);
			
	public int showMenu(){
		
		System.out.println("=================================");
		System.out.println("-----------Account Menu----------");
		System.out.println("=================================");
		
		System.out.println("Enter 1 for Create Account");
		System.out.println("Enter 2 for Deposite Amount");
		System.out.println("Enter 3 for Withdraw Amount");
		System.out.println("Enter 4 for Check Balance");
		System.out.println("Enter 5 for Transfer Money");
		System.out.println("Enter 6 for View Account Details");
		System.out.println("Enter 7 for View All Account ");
		System.out.println("Enter 8 for Delete Account ");
		
		System.out.println("Enter 9 for Exit........... ");
		
		System.out.println("----------------------------------");
		return sc.nextInt();
	}
	
	public int getId() {
	
		System.out.println("Enter Account Id : ");
		return sc.nextInt();
	}
	public String getAccountHolderName() {
		sc.nextLine();
		System.out.println("Enter Accout Holder name : ");
		return sc.nextLine();
	}
	public String getAccountNumber() {
		sc.nextLine();
		System.out.println("Enter Accout Number : ");
		return sc.nextLine();
	}
	public String getPin() {
		System.out.println("Enter Pin : ");
		return sc.nextLine();
	}
	public double getBalance() {
		System.out.println("Enter the balance : ");
		return sc.nextDouble();
	}
	public String getMobileNumber() {
		sc.nextLine();
		System.out.println("Enter Mobile Number : ");
		return sc.nextLine();
	}
	public String getEmail() {
		System.out.println("Enter Email : ");
		return sc.nextLine();
	}

}
