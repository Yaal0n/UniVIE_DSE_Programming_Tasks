package main;

import java.io.IOException;

import java.net.ServerSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ServerHandler {
	private static int port = 1254;
	private static EProtocolType protocolType = EProtocolType.TCP;
	private final static int serverAmount = 2;
	private final static int iterationAmount = 1000;
	
	
	public static void main(String args[]) throws IOException { 
		ExecutorService executor = Executors.newFixedThreadPool(serverAmount);
		ServerSocket serverSocket = new ServerSocket(port);
		
		for(int i = 0; i < serverAmount; i++) {
			int iterationPerServer = iterationAmount/serverAmount;
			Runnable serverWorker = null;
			
			switch(protocolType) {
				case TCP:
					serverWorker = new TCPServerWorker(serverSocket.accept(), iterationPerServer, i);
					break;
				case UDP:
					serverWorker = new UDPServerWorker();
					break;
				default:
					break;
			}
			
			if(serverWorker != null) {
				executor.submit(serverWorker);	
			}
			
		}
		
		executor.shutdown();
		
	}
}
	


