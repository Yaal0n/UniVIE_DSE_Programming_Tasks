package main;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ServerWorker implements Runnable {
	private Socket socket;
	private InputStream inStream;
	private OutputStream outStream;
	private DataOutputStream dataOut;
	private DataInputStream dataIn;
	
	public ServerWorker(Socket s1) throws IOException {
		socket = s1;
		inStream = s1.getInputStream();
		outStream = s1.getOutputStream();
		dataOut = new DataOutputStream(outStream);
		dataIn = new DataInputStream(inStream);
	}

	@Override
	public void run() {
		try {
			//increment1();
			receiveMessageObject();
			socket.close();
			inStream.close();
			outStream.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	private void receiveMessageObject() throws IOException {
		Marshaller con = new Marshaller();
		String receivedM = new String(dataIn.readUTF());
		System.out.println("Server received String:  " + receivedM);
		
		String mObject = new String(dataIn.readUTF());
		MessageObject result = con.unMarshall(mObject);
		System.out.println("Server received: " + result);
		
		result.incrementNumber();
		
		
		
		dataOut.writeUTF(con.marshallMessageObject(result));
	}

	
}
