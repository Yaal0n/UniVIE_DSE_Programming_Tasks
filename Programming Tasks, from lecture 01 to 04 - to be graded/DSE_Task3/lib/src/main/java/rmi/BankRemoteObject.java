package rmi;

import java.rmi.RemoteException;

import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import bankingLogic.BankAccount;
import bankingLogic.NotEnoughMoneyException;
import bankingLogic.Transaction;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import soap.SOAPBankService;
import soap.TransferMoney;

@WebService
public class BankRemoteObject extends UnicastRemoteObject implements IBankMethods{
	private final double numberOfAccounts = 10;
	private final double totalCapital = 100000;
	private Map<Integer, BankAccount> bankAccounts;
	
	
	public BankRemoteObject() throws RemoteException{
		ExecutorService executor = Executors.newFixedThreadPool(10);
		bankAccounts = new HashMap<>();

		for(int i = 0; i < numberOfAccounts; i++) {
			BlockingQueue<Transaction> transactionJobs = new LinkedBlockingQueue<Transaction>();
			Double accountBalance = totalCapital/numberOfAccounts;
			BankAccount account = new BankAccount(accountBalance, i, transactionJobs);
			
			bankAccounts.put(account.getAccountID(), account);
			executor.submit(account);
		}
	}
	

	@Override
	public boolean transferMoney(int senderAccountID, int receiverAccountID, double amountMoney) throws RemoteException {
		BankAccount fromAccount = bankAccounts.get(senderAccountID);
		BankAccount toAccount = bankAccounts.get(receiverAccountID);
		Transaction transaction = new Transaction(senderAccountID, receiverAccountID, amountMoney);
		
		if(fromAccount.hasEnoughBalance(amountMoney)) {
			fromAccount.receiveTransactionJob(transaction);
			toAccount.receiveTransactionJob(transaction);
		} else {
			throw new NotEnoughMoneyException();
		}
		
		
		return auditBankCapital();
	}


	@Override
	public boolean auditBankCapital() throws RemoteException {
		double checkSum = 0;
		
		for(Map.Entry<Integer, BankAccount> account:bankAccounts.entrySet()) {
			checkSum += account.getValue().getBalance();
		}
		
		return checkSum == totalCapital;
	}

	@Override
	public void displayAuditOverview() {
		for(Map.Entry<Integer, BankAccount> account:bankAccounts.entrySet()) {
			System.out.println("Account " + account.getKey() + " Balance: " + account.getValue().getBalance() + "€ \n");	
		}
	}


//	@Override
//	public boolean transferMoney(TransferMoney parameters) {
//		int fromAccount = parameters.getSenderAccountID().intValue();
//		int toAccount = parameters.getReceiverAccountID().intValue();
//		double amountMoney = parameters.getAmountMoney();
//		boolean result = false; 
//		
//		try {
//			result = transferMoney(fromAccount, toAccount, amountMoney);
//		} catch (RemoteException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		return result;
//	}


}
