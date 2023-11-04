package main;

import java.util.concurrent.BlockingQueue;


public class BankAccount implements Runnable{
	private int accountID;
	private double balance;
	private BlockingQueue<Transaction> transactions;
	
	public BankAccount(double accountBalance, int ID, BlockingQueue<Transaction> incomingTransactions) {
		balance = accountBalance;
		accountID = ID;
		transactions = incomingTransactions;
	}
	
	public void receiveTransactionJob(Transaction transaction) {
		transactions.add(transaction);
	}
	
	public int getAccountID() {
		return accountID;
	}

	public double getBalance() {
		return balance;
	}
	
	public synchronized void addBalance(double amount) {
		System.out.println("Adding money:" + amount);
		balance += amount;
	}
	
	public synchronized void deductBalance(double amount) {
		System.out.println("Deducting money:" + amount);
		balance -= amount;
	}
	
	public synchronized boolean hasEnoughBalance(double amountMoney) {
		return amountMoney <= balance;
	}
	
	private void processTransaction(Transaction transaction) throws InvalidTransactionException, NotEnoughMoneyException {
		System.out.println("Processing transaction");
		double transactionAmount = transaction.getTransactionAmount();
		
		switch (transaction.getTransactionDirection(accountID)) {
		case RECEIVE:
			addBalance(transaction.getTransactionAmount());
			break;
		case GIVE:
			if(this.hasEnoughBalance(transactionAmount)) {
				deductBalance(transaction.getTransactionAmount());	
			} else {
				throw new NotEnoughMoneyException();
			}
		default:
			break;
		}
	}

	@Override
	public void run() {
		System.out.println("Bank account " + accountID + " running ...");
		while (Thread.currentThread().isAlive()) {
			try {
				processTransaction(transactions.take());
			} catch (InvalidTransactionException | InterruptedException | NotEnoughMoneyException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}
