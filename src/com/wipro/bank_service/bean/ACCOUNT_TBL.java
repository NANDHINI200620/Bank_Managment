package com.wipro.bank_service.bean;

public class ACCOUNT_TBL {
	 int Account_Number;
	 public ACCOUNT_TBL(int Account_Number,String Customer_Name,int Balance) {
		 this.Account_Number=Account_Number;
		 this.Customer_Name=Customer_Name;
		 this.Balance=Balance;
	 }
     public int getAccount_Number() {
		return Account_Number;
	}
	public void setAccount_Number(int account_Number) {
		Account_Number = account_Number;
	}
	public String getCustomer_Name() {
		return Customer_Name;
	}
	public void setCustomer_Name(String customer_Name) {
		Customer_Name = customer_Name;
	}
	public int getBalance() {
		return Balance;
	}
	public void setBalance(int balance) {
		Balance = balance;
	}
	String Customer_Name ;
     int Balance ;
}
