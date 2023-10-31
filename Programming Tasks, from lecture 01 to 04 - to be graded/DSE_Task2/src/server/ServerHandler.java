package server;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import helpers.EProtocolType;


public class ServerHandler {
	private static int port = 1254;
	private static EProtocolType protocolType = EProtocolType.UDP;
	private final static int serverAmount = 1;
	private final static int iterationAmount = 1000;
	
	
	public static void main(String args[]) throws IOException { 
		ExecutorService executor = Executors.newFixedThreadPool(serverAmount);
		ServerSocket tcpSocket = null;
		DatagramSocket udpSocket = null;
		
		switch (protocolType) {
		case TCP:
			tcpSocket = new ServerSocket(port);
			break;
		case UDP:
			udpSocket = new DatagramSocket(port);
			break;
		default:
			break;
		}
		
		for(int i = 0; i < serverAmount; i++) {
			int iterationPerServer = iterationAmount/serverAmount;
			Runnable serverWorker = null;
			
			switch(protocolType) {
				case TCP:
					serverWorker = new TCPServerWorker(tcpSocket.accept(), iterationPerServer, i);
					break;
				case UDP:
					serverWorker = new UDPServerWorker(udpSocket, iterationPerServer, i);
					break;
				default:
					break;
			}
			
			if(serverWorker != null) {
				executor.submit(serverWorker);	
			}
			
		}
		
		executor.shutdown();
		
//		if(tcpSocket != null) {
//			tcpSocket.close();
//		}
//		
//		if(udpSocket != null) {
//			udpSocket.close();
//		}
		
		System.out.println("Protocol: " + protocolType + ", Iterations: " + iterationAmount);
		
	}
}
	


