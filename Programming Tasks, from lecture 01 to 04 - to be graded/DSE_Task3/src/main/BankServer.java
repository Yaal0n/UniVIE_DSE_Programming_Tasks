package main;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BankServer {
	private final static int port = 1054;

	public static void main(String[] args) {
		try {
			LocateRegistry.createRegistry(port);
			Naming.rebind("rmi://localhost:" + port + "/Bank", new BankRemoteObject());
		} catch (RemoteException | MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
