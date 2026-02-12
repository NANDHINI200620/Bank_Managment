package com.wipro.bank.dao;
import java.sql.Date;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.wipro.bank.util.DBUtil;
import com.wipro.bank_service.bean.TransferBean;

public class BankDAO {

    public int generatesequenceNumber() {
    	Connection connection = DBUtil.getDBConnection();
        String sql = "select transactionId_seq1.NEXTVAL from dual";
        try {
             PreparedStatement a = connection.prepareStatement(sql);
             ResultSet rs = a.executeQuery(); {
rs.next();
int sequenceNo=rs.getInt(1);
return sequenceNo;
        }
        }catch (SQLException e) {
            e.printStackTrace();
        return 0;
    }
    }

    public boolean validateAccount(String AccountNumber) {
    	Connection connection = DBUtil.getDBConnection();
    	String query = "select * from ACCOUNT_TBL where Account_Number=?";
        try (
             PreparedStatement a = connection.prepareStatement(query)) {
            a.setString(1, AccountNumber);
            ResultSet rs = a.executeQuery(); {
               if (rs.next()) {
            	   return true;
               }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public float findBalance(String accountNumber){
    	if(validateAccount(accountNumber)) {
        Connection connection = DBUtil.getDBConnection();
        String query="select balance from ACCOUNT_TBL where Account_Number=?";
        try {
            PreparedStatement a=connection.prepareStatement(query);
            a.setString(1, accountNumber);
            ResultSet rs=a.executeQuery();
            rs.next();
            float balance=rs.getFloat(1);
                return balance;
        } catch (SQLException e) {
            return -1;
            }
    	}
    	else {
    		return -1;
    	}
    }
    public boolean updateBalance(String accountNumber, float newBalance) {
        String sql = "UPDATE ACCOUNT_TBL SET BALANCE = ? WHERE ACCOUNT_NUMBER = ?";
        Connection connection = DBUtil.getDBConnection();
        try {
        	int s=0;
             PreparedStatement a = connection.prepareStatement(sql); {
            a.setFloat(1, newBalance);
            a.setString(2, accountNumber);
             s=a.executeUpdate();
 if(s>0) {
	 return true;
 }
 return false;}
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean transferMoney(TransferBean transferBean) {
		transferBean.setTransactionID(generatesequenceNumber());
		Connection connection=DBUtil.getDBConnection();
		String query="Insert into TRANSFER_TBL values(?,?,?,?,?)";
		try {
			PreparedStatement a=connection.prepareStatement(query);
			a.setInt(1,transferBean.getTransactionID());
			a.setString(2, transferBean.getFromAccountNumber());
			a.setString(3,transferBean.getToAccountNumber());
			Date d=new Date(transferBean.getDateOfTransaction().getTime());
			a.setDate(4,d);
			a.setFloat(5, transferBean.getAmount());
			int rows=a.executeUpdate();
			if(rows>0) {
				return true;
			}
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		
		
	}
	}
	
}
