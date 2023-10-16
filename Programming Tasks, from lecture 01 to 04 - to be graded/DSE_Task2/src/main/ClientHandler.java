package main;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ClientHandler {
	
	public static void main(String[] args) throws IOException {
		SimpleClient client = new SimpleClient();
		
		Thread requestingClient = new Thread(client);
		requestingClient.start();
		
	}
}
