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
		
		// 1)
		int receivedM = dataIn.readInt();
		System.out.println("1) Server received number to increment:  " + receivedM);
		receivedM++;
		dataOut.writeInt(receivedM);
		

		// 2)

		int dataLength = dataIn.readInt();
		byte[] receivedData = new byte[dataLength];
		dataIn.readFully(receivedData);
		MessageObject result = con.unMarshall(receivedData);
		System.out.println("2) Server received: " + result);
		
		result.incrementNumber();
		
		dataOut.writeInt(dataLength);
		dataOut.flush();
		dataOut.write(con.marshallMessageObject(result));
		dataOut.flush();
		
		
		// 3)
		for(int i = 0; i < 1000; i++) {
			int dataLengthOfBlob = dataIn.readInt();
			byte[] dataBlobReceived = new byte[dataLengthOfBlob];
			dataIn.readFully(dataBlobReceived);
			
			System.out.println("3) Server received: " + dataBlobReceived);
			
			dataOut.writeInt(dataBlobReceived.length);
			dataOut.flush();
			dataOut.write(dataBlobReceived);
			dataOut.flush();
			System.out.println("Server sent dataBlob back");	
		}
				
//		dataOut.writeUTF(con.marshallMessageObject(result));
	}

	
}
