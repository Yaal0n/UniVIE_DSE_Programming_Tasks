package main;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleTCPServer {
	private Marshaller converter = new Marshaller();
	private static int port = 1254;
	
	
	public static void main(String args[]) throws IOException { 
		ServerSocket s = new ServerSocket(port);
		ServerWorker requestSocket = new ServerWorker(s.accept());
		
		Thread socket = new Thread(requestSocket);
		socket.start();		
	}
	

}
