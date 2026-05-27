package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class account {
	
	private int id;
	private String accountHolderName;
	private String accountNumber;
	private String pin;
	private double balance;
	private String mobileNumber;
	private String email;
	
	public account(String accountHolderName, String accountNumber, String pin, double balance, String mobileNumber,
			String email) {
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.pin = pin;
		this.balance = balance;
		this.mobileNumber = mobileNumber;
		this.email = email;
	}

	public account(double balance, String accountNumber) {
		super();
		this.balance = balance;
		this.accountNumber = accountNumber;
	}

	public account(String accountNumber) {
		super();
		this.accountNumber = accountNumber;
	}
	
	
	

	
	
	

}
