package bank_Controller;

import Bank_views.view;
import bankDAO.AccountDAO;
import entity.account;

public class AccountController {
	
	private view view;
	private AccountDAO dao;
	public AccountController(Bank_views.view view, AccountDAO dao) {
		super();
		this.view = view;
		this.dao = dao;
	}
	
	public void run() {

	      while (true) {

	        int choice = view.showMenu();

	         switch (choice) {

	              case 1:{
	            	  String name = view.getAccountHolderName();
	            	  String accNumber = view.getAccountNumber();
	            	  String pin = view.getPin();
	            	  
	            	  Double balance = view.getBalance();
	            	  String moNumber =  view.getMobileNumber();
	            	  String Email = view.getEmail();
	            	  
	            	  account ac = new account(name, accNumber, pin, balance, moNumber, Email);
	            	  int i = dao.createAccount(ac);
	            	  System.out.println(i != 0 ? "success.." : "something went wrong");	
	              }
	              break;
	              
	              case 2:{
	            	  Double balance = view.getBalance();
	            	  String accNumber = view.getAccountNumber();
	            	  account dt = new account(balance, accNumber);
	            	  int j = dao.depositAmount(dt);
	            	  System.out.println(j != 0 ? "Success..." : "Somthing went wrong");

	              }
	              break;
	              
	              case 3:{
	            	  Double amount = view.getBalance();
	            	  String accNummber = view.getAccountNumber();
	            	  
	            	 int j = dao.withdrawAmmount(accNummber, amount);
	            	 System.out.println(j != 0 ? "Success..." : "Somthing went wrong");
	            	
	              }
	              break;
	              
	              case 4:{
	            	  String accNumber = view.getAccountNumber();
	            	  Double balance = dao.checkBalance(accNumber);
	            	  
	            	  if(balance != 0) {
	            		  System.out.println("current balance: " + balance); 
	            	  }
	              }
	              break;
	              
				  case 5:{
					  String senderAccNo = view.getAccountNumber();
					  double amount = view.getBalance();
					  String recivierAccNo = view.getAccountNumber();
					  
					  dao.transferMoney(senderAccNo, recivierAccNo, amount);
				
	  
				  }
				  break;
	              
				  case 6:{
					  String accNumber = view.getAccountNumber();
					  dao.viewAccountDetails(accNumber);
	            	  
	              }
	              break;
	              
				  case 7:{
					  dao.viewAllAccount();
	              }
	              break;
	              
				  case 8:{
	            	  String acNumber = view.getAccountNumber();
	            	  int i = dao.accountDelete(acNumber);
	            	  
	            	  System.out.println(i != 0? "success" : "something went wrong");
	              }
	              break;
	              
				  case 9:
		             System.out.println("Exited...");
		              return;

		          default:
		          System.out.println("Invalid choice!");
		         }
	              
	         }
	      }
	}
