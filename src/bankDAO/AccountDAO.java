package bankDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import entity.account;

public class AccountDAO {
	
	public int createAccount(account a) { //Create account------- DONE==
		
		int j = 0;
		
		try {
			Connection con = DBunit.makeConnection();
			
			String query = "insert into account(accountHolderName, accountNumber, pin, balance, mobileNumber, email) Values(?, ?, ?, ?, ?, ?)";
			PreparedStatement ps =  con.prepareStatement(query);
			
			ps.setString(1, a.getAccountHolderName());
			ps.setString(2, a.getAccountNumber());
			ps.setString(3, a.getPin());
			ps.setDouble(4, a.getBalance());
			ps.setString(5, a.getMobileNumber());
			ps.setString(6, a.getEmail());
			
			int i = ps.executeUpdate();
			
			if(i != 0 ) {
				System.out.println("Account Created");
			}else {
				System.out.println("Failed");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return j;
	}
	
	public int depositAmount(account a) { //Deposite----DONE==
		
		int j = 0;
		try {

			Connection con = DBunit.makeConnection();
			con.setAutoCommit(false);
			
			String query = "update account set balance = balance+? where accountNumber = ?";
			PreparedStatement ps =  con.prepareStatement(query);
			
			ps.setDouble(1, a.getBalance());
			ps.setString(2, a.getAccountNumber());
			
			
			int i = ps.executeUpdate();
			
			if(i != 0 ) {
				con.commit();	
				System.out.println("Amount Diposited");
				j=i;
			}else {
				System.out.println("Account Not Found");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return j;
	}
	
		public int withdrawAmmount(String accountNumber, double amount) { // Withdraw-------DONE-----
			int j = 0;
			try {
				Connection con = DBunit.makeConnection();
				con.setAutoCommit(false);
				String query = "update account set balance = balance - ? where accountNumber =? and balance >= ?";
				PreparedStatement ps =  con.prepareStatement(query);
				ps.setDouble(1, amount);
				ps.setString(2, accountNumber);
				ps.setDouble(3, amount);
				
				
				int i = ps.executeUpdate();
				
				if(i != 0 ) {
					con.commit();
					System.out.println("Amount   Withdrawn");
					j = i;
				}else {
					System.out.println("Account Not Found");
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return j;
	}
		
		public double checkBalance(String accountNumber) { // Check Balance--------DONE----
			
			double balance = 0;
			try {
				Connection con = DBunit.makeConnection();
				con.setAutoCommit(false);
				String query = "select balance from account where accountNumber =?";
				PreparedStatement ps =  con.prepareStatement(query);
				
				ps.setString(1, accountNumber);
				ResultSet rs = ps.executeQuery();
				
				if(rs.next()) {
					balance = rs.getDouble("balance");
				}else {
					System.out.println("Acount Not Found");
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		return balance;
	}
		
		public void transferMoney(String SenderAccount, String ReceiverAccount, double amount) { // TransferMoney-------------------------------
			
			try {
				Connection con = DBunit.makeConnection();
				con.setAutoCommit(false);
				
				String withdrawQuery = "update account set balance = balance-? where accountNumber=? and balance >= ?";
				PreparedStatement ps1 =  con.prepareStatement(withdrawQuery);
				
				ps1.setDouble(1, amount);
				ps1.setString(2, SenderAccount);
				ps1.setDouble(3, amount);
				
				int withdraw = ps1.executeUpdate();
				
				if(withdraw > 0) {
					
					String depositeQuery = "update account set balance = balance+? where accountNumber=?";
					PreparedStatement ps2 = con.prepareStatement(depositeQuery);
					
					ps2.setDouble(1, amount);
					ps2.setString(2, ReceiverAccount);
					
					int deposit = ps2.executeUpdate();
					
					if(deposit > 0) {
						con.commit();
						System.out.println("money Transfered");
					}else {
						System.out.println("Transfer Failed");
					}
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}
		
		public void viewAccountDetails(String accountNumber) { // View account details
			 
		    try {
		    	Connection con = DBunit.makeConnection();
				con.setAutoCommit(false);
		 
		        String query ="select * from account where accountNumber=?";
		 
		        PreparedStatement ps =
		        con.prepareStatement(query);
		 
		        ps.setString(1, accountNumber);
		 
		        ResultSet rs = ps.executeQuery();
		 
		        if(rs.next()) {
		 
		            System.out.println("ID : " + rs.getInt("id"));
		            System.out.println("Holder Name : " + rs.getString("accountHolderName"));
		            System.out.println("Account Number : " + rs.getInt("accountNumber"));
		            System.out.println("Balance : " + rs.getDouble("balance"));
		            System.out.println("Mobile : " + rs.getString("mobileNumber"));
		            System.out.println("email : " + rs.getString("email"));
		 
		        } else {
		            System.out.println("Account Not Found");
		        }
		 
		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		}
		
		public void viewAllAccount() { // View all account DONE===
			 
		    try {
		    	Connection con = DBunit.makeConnection();
				con.setAutoCommit(false);
		 
		        String query ="select * from account";
		 
		        PreparedStatement ps = con.prepareStatement(query);

		        ResultSet rs = ps.executeQuery();
		 
		        while(rs.next()) {
		 
		            System.out.println("ID : " + rs.getInt("id"));
		            System.out.println("Holder Name : " + rs.getString("accountHolderName"));
		            System.out.println("Account Number : " + rs.getInt("accountNumber"));
		            System.out.println("Balance : " + rs.getDouble("balance"));
		            System.out.println("Mobile : " + rs.getString("mobileNumber"));
		            System.out.println("email : " + rs.getString("email"));
		 
		        } 
		 
		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		}
		
		public int accountDelete(String accountNumber) { // Delete account DONE===
			 
			int j = 0;
		    try {
		    	Connection con = DBunit.makeConnection();
//				con.setAutoCommit(false);
		 
		        String query ="delete from account where accountNumber =?";
		 
		        PreparedStatement ps = con.prepareStatement(query);
		 
		        ps.setString(1, accountNumber);
		 
		        j = ps.executeUpdate();
		 
//		        if(row >0 ) {
//		        		System.out.println("Account delete Successfully");
//		        } else {
//		            System.out.println("Account Not Found");
//		        }
		 
		    } catch(Exception e) {
		        e.printStackTrace();
		    }
		    return j;
		}	
	
}
