package main;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class SimpleClient implements Runnable{
	private Marshaller converter = new Marshaller();
	private static int port = 1254;
	

	@Override
	public void run() {
		try {
			Socket s1 = new Socket("localhost", port);
			//sending message
			OutputStream s1out = s1.getOutputStream(); 
			DataOutputStream dos = new DataOutputStream(s1out); // Send a string
			dos.writeUTF("Hello Server. I am Client");
			MessageObject clientMessage = new MessageObject(5, "Client");
			String marshalledMessage = converter.marshallMessageObject(clientMessage);
			dos.writeUTF(marshalledMessage);
			
			//receiving message
			InputStream s1In = s1.getInputStream(); 
			DataInputStream dis = new DataInputStream(s1In); 
			
			String received = dis.readUTF();
			MessageObject mObj = converter.unMarshall(received);
			
			System.out.println("Client received: " + mObj);
			
			//closing everything
			
			s1In.close();
			s1.close();
			s1out.close();
			dos.close();
			dis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
				
	}

}
