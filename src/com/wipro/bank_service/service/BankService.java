package com.wipro.bank_service.service;
import com.wipro.bank.util.InsufficientFundsException;
import com.wipro.bank.dao.BankDAO;
import com.wipro.bank_service.bean.TransferBean;
public class BankService {

     BankDAO bankDAO = new BankDAO();
    public String checkBalance(String accountNumber) {
        if (bankDAO.validateAccount(accountNumber)) {
            float balance = bankDAO.findBalance(accountNumber);
            return "BALANCE IS " + balance;
        } else {
            return "ACCOUNT NUMBER IS INVALID";
        }
    }
    public String transfer(TransferBean transferBean) {
try {
	BankDAO bankDAO = new BankDAO();
        if (transferBean == null) {
            return "invalid";
        }
        String fromAcc=transferBean.getFromAccountNumber();
		String toAcc=transferBean.getToAccountNumber();
		if((bankDAO.validateAccount(fromAcc)==true) && (bankDAO.validateAccount(toAcc)==true)) {
			if(bankDAO.findBalance(fromAcc)>= transferBean.getAmount()) {
				float fromac=bankDAO.findBalance(fromAcc)-transferBean.getAmount();
				float toac=bankDAO.findBalance(toAcc)+transferBean.getAmount();
				
				bankDAO.updateBalance(toAcc, toac);
				bankDAO.updateBalance(fromAcc, fromac);
				bankDAO.transferMoney(transferBean);
				return "SUCCESS";
			}
				throw new InsufficientFundsException();
			
		}
		else {
			return "INVALID ACCOUNT";
		}
			
	}catch(InsufficientFundsException e) {
		return e.toString();
	}
	}	
}
