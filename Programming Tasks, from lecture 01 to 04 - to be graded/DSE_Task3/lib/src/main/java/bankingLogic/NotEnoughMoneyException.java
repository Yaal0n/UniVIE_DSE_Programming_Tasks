package bankingLogic;

import java.rmi.RemoteException;

public class NotEnoughMoneyException extends RemoteException{
	public NotEnoughMoneyException() {
		super("Not enough money in the bank account.");
	}
}
