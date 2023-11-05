package bankingLogic;

public class Transaction {
	private int fromAccountID;
	private int toAccountID;
	private double transactionAmount;
	
	public Transaction(int fromAccountID, int toAccountID, double transactionAmount) {
		this.fromAccountID = fromAccountID;
		this.toAccountID = toAccountID;
		this.transactionAmount = transactionAmount;
	}
	
	public ETransactionSide getTransactionDirection(int accountID) throws InvalidTransactionException {
		if(accountID == fromAccountID) {
			return ETransactionSide.GIVE;
		}
		
		if(accountID == toAccountID) {
			return ETransactionSide.RECEIVE;
		}
		
		throw new InvalidTransactionException();
	}
	
	public double getTransactionAmount() {
		return transactionAmount;
	}
}
