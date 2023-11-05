package server;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import jakarta.xml.ws.Endpoint;
import rmi.BankRemoteObject;

public class BankServer {
	private final static int port = 1054;

	public static void main(String[] args) {
		String address = "http://localhost:8011/SOAPBankService";
		
//		
//		try {
//			Endpoint.publish(address, new BankRemoteObject());
//		} catch (RemoteException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
		
		System.out.println("Listening: " + address);
		
		try {
			LocateRegistry.createRegistry(port);
			Naming.rebind("rmi://localhost:" + port + "/Bank", new BankRemoteObject());
		} catch (RemoteException | MalformedURLException e) {
			e.printStackTrace();
		}
		

	}

}
