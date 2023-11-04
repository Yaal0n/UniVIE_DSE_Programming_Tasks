package main;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.server.UID;

public interface IBankMethods extends Remote{
	public boolean auditBankCapital() throws RemoteException;
	public void displayAuditOverview() throws RemoteException;
	boolean transferMoney(int senderAccountID, int receiverAccountID, double amountMoney) throws RemoteException; 
	
}
