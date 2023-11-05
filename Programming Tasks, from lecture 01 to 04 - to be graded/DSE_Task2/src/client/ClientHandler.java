package client;


import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import helpers.EProtocolType;


public class ClientHandler {
	private static EProtocolType protocolType = EProtocolType.TCP;
	private final static int clientAmount = 4;
	private final static int iterationAmount = 1000;
	
	public static void main(String[] args) throws IOException {
		ExecutorService executor = Executors.newFixedThreadPool(clientAmount);
		
		for(int i = 0; i < clientAmount; i++) {
			int iterationPerClient = iterationAmount/clientAmount;
			Runnable client = null;
			
			switch(protocolType) {
				case TCP:
					client = new SimpleTCPClient(iterationPerClient, i);
					break;
				case UDP:
					client = new SimpleUDPClient(iterationPerClient, i);
					break;
				default:
					break;
			}
			
			if(client != null) {
				executor.submit(client);	
			}
			
		}
		
		executor.shutdown();
		
		System.out.println("Protocol: " + protocolType + ", Iterations: " + iterationAmount);
		
	}
}
