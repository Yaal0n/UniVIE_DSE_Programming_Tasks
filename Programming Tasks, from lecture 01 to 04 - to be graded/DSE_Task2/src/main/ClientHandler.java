package main;


import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ClientHandler {
	private static EProtocolType protocolType = EProtocolType.TCP;
	private final static int clientAmount = 2;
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
					client = new SimpleUDPClient(iterationPerClient);
					break;
				default:
					break;
			}
			
			if(client != null) {
				executor.submit(client);	
			}
			
		}
		
		executor.shutdown();
		
	}
}
