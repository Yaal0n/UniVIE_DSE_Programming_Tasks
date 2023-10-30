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
	private int kibiByteInByte = 1024;
	

	@Override
	public void run() {
		try (Socket s1 = new Socket("localhost", port);
				OutputStream s1out = s1.getOutputStream();	
				DataOutputStream dos = new DataOutputStream(s1out); // Send a string
				InputStream s1In = s1.getInputStream();
				DataInputStream dis = new DataInputStream(s1In); 
				) {
			 
			// 1) 
			
			dos.writeInt(100);
			System.out.println("1) Client received: " + dis.readInt());

			
			// 2)
			
			MessageObject clientMessage = new MessageObject(5, "Client", 128*kibiByteInByte);
			byte[] marshalledMessage = converter.marshallMessageObject(clientMessage);
			dos.writeInt(marshalledMessage.length);
			dos.flush();
			dos.write(marshalledMessage);
			dos.flush();
			
			//receiving message
			int receivedDataLength = dis.readInt();
			byte[] received = new byte[receivedDataLength];
			dis.readFully(received);
			MessageObject mObj = converter.unMarshall(received);
			
			System.out.println("2) Client received: " + mObj);
			
			
			// 3)
			
			double avgTransmissionTime = 0;
			double sumTransmissionTime = 0;
			
			for(int i = 0; i < 1000; i++) {
				MessageObject messageWithDataBlob = new MessageObject(5, "ClientDataBlob", System.currentTimeMillis(), 128*kibiByteInByte);
				byte[] marshalledMessageWithDataBlob = converter.marshallMessageObject(messageWithDataBlob);
				
				dos.writeInt(marshalledMessageWithDataBlob.length);
				dos.flush();
				dos.write(marshalledMessageWithDataBlob);
				dos.flush();
				
				System.out.println("3) Client sent: " + marshalledMessageWithDataBlob);
				
				int dataLength = dis.readInt();
				byte[] receivedDataBlob = new byte[dataLength];
				dis.readFully(receivedDataBlob);
				
				MessageObject dataBlobResult = converter.unMarshall(receivedDataBlob);
				dataBlobResult.setTimestamp(System.currentTimeMillis());
				System.out.println("1st timestamp: " + dataBlobResult.getTimestamp() + ", 2nd timestamp: " + messageWithDataBlob.getTimestamp());
				System.out.println("Timestamp difference: " + (dataBlobResult.getTimestamp() - messageWithDataBlob.getTimestamp()));
				sumTransmissionTime += dataBlobResult.getTimestamp() - messageWithDataBlob.getTimestamp();
			}
			
			avgTransmissionTime = sumTransmissionTime/1000;
			System.out.println("Average transmission time of dataBlob with " + kibiByteInByte + " bytes size: " + avgTransmissionTime + ", Sum: " + sumTransmissionTime);
	
		} catch (Exception e) {
			e.printStackTrace();
		}
				
	}

}
