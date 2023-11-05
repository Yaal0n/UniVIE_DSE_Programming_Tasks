package bankingLogic;

public class InvalidTransactionException extends Exception {

	public InvalidTransactionException() {
		super("Transaction couldn't be processed!");
	}
}
