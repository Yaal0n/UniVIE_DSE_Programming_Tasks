package rmi;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.Registry;
import java.util.Random;

public class RMIClient {
	private final static int port = 1054;

	public static void main(String[] args) {
		try {
			var bank = (IBankMethods) Naming.lookup("rmi://localhost:" + port + "/Bank");
			bank.displayAuditOverview();
			Random rnd = new Random();
			
			for(int i = 0; i < 1000; i++) {
				int toAccount = rnd.nextInt(10);
				int fromAccount = rnd.nextInt(10);
				double money = rnd.nextDouble(10000);
				
				if(toAccount != fromAccount) {
					try {
						bank.transferMoney(fromAccount, toAccount, money);	
					} catch (RemoteException e) {
						System.err.println("Account " + fromAccount + " doesn't have enough balance for transaction nr. " + i);
					}
					
				}
				System.out.println("Audit result after transaction nr. " + i + ": " + bank.auditBankCapital());
			}
			bank.displayAuditOverview();
		} catch (MalformedURLException | RemoteException | NotBoundException e) {
			e.printStackTrace();
		}

	}

}
