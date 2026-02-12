package com.wipro.bank_service.bean;

import java.util.Date;

public class TransferBean {
    private int transactionId;
    private String fromAccountNumber;
    private String toAccountNumber;
    private float amount;
    private Date dateOfTransaction;
    public TransferBean(int transactionId,String fromAccountNumber, String toAccountNumber,Date dateOfTransaction,float amount){
		 this.transactionId=transactionId;
		 this.fromAccountNumber=fromAccountNumber;
		 this.toAccountNumber=toAccountNumber;
		 this.dateOfTransaction=dateOfTransaction;
		 this.amount=amount;
	}
public TransferBean() {
}

    public int getTransactionID() {
        return transactionId;
    }
    public void setTransactionID(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }
    public void setFromAccountNumber(String fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

    public String getToAccountNumber() {
        return toAccountNumber;
    }
    public void setToAccountNumber(String toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }

    public float getAmount() {
        return amount;
    }
    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Date getDateOfTransaction() {
        return dateOfTransaction;
    }
    public void setDateOfTransaction(Date dateOfTransaction) {
        this.dateOfTransaction = dateOfTransaction;
    }
}
