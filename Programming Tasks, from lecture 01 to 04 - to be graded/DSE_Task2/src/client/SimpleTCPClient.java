package client;


import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

import java.io.OutputStream;

import java.net.Socket;
import java.util.concurrent.Flow.Subscriber;

import helpers.Marshaller;
import helpers.MessageObject;
import helpers.Subtasks;

public class SimpleTCPClient implements Runnable, Subtasks{
	private static int port = 1254;
	private int kibiByte = 1024;
	private int amountKibiByte = 128;
	private Marshaller converter = new Marshaller();
	private int iterationAmount;
	private int id; 
//	Socket socket;
//	OutputStream outputStream;	
	DataOutputStream dataOutputStream;
//	InputStream inputStream;
	DataInputStream dataInputStream; 
	
	public SimpleTCPClient(int messageAmount, int clientID) {
		iterationAmount = messageAmount;
		id = clientID;
	}
	@Override
	public void run() {
		try (Socket socket = new Socket("localhost", port);
				OutputStream outStream = socket.getOutputStream();	
				DataOutputStream dataOut = new DataOutputStream(outStream);
				InputStream inStream = socket.getInputStream();
				DataInputStream dataIn = new DataInputStream(inStream); 
			) {
			 
//			socket = localHostSocket;
//			outputStream = outStream;
			dataOutputStream = dataOut;
//			inputStream = inStream;
			dataInputStream = dataIn;
			
			subtask1();
			subtask2();
			subtask3();
	
		} catch (Exception e) {
			e.printStackTrace();
		}
				
	}
	
	@Override
	public void subtask1() throws IOException {
		dataOutputStream.writeInt(100);
		System.out.println("Subtask 1) Client received: " + dataInputStream.readInt());
	}
	
	@Override
	public void subtask2() throws IOException {
		MessageObject clientMessage = new MessageObject(5, "TCP Client", amountKibiByte*kibiByte);
		byte[] marshalledMessage = converter.marshallMessageObject(clientMessage);
		dataOutputStream.writeInt(marshalledMessage.length);
		dataOutputStream.flush();
		dataOutputStream.writeInt(clientMessage.getDataBlobSize());
		dataOutputStream.flush();
		dataOutputStream.write(marshalledMessage);
		dataOutputStream.flush();
		

		int receivedDataLength = dataInputStream.readInt();
		int receivedDataBlobSize = dataInputStream.readInt();
		byte[] received = new byte[receivedDataLength];
		dataInputStream.readFully(received);
		MessageObject mObj = converter.unMarshall(received, receivedDataBlobSize);
		
		System.out.println("Subtask 2) Client received: " + mObj);
	}
	
	@Override
	public void subtask3() throws IOException {
		double avgTransmissionTime = 0;
		double sumTransmissionTime = 0;
		
		for(int i = 0; i < iterationAmount; i++) {
			MessageObject messageWithDataBlob = new MessageObject(5, "TCP ClientDataBlob", System.currentTimeMillis(), amountKibiByte*kibiByte);
			byte[] marshalledMessageWithDataBlob = converter.marshallMessageObject(messageWithDataBlob);
			
			dataOutputStream.writeInt(marshalledMessageWithDataBlob.length);
			dataOutputStream.flush();
			dataOutputStream.writeInt(messageWithDataBlob.getDataBlobSize());
			dataOutputStream.flush();
			dataOutputStream.write(marshalledMessageWithDataBlob);
			dataOutputStream.flush();
			
			int dataLength = dataInputStream.readInt();
			int dataBlobLength = dataInputStream.readInt();
			byte[] receivedDataBlob = new byte[dataLength];
			dataInputStream.readFully(receivedDataBlob);
			
			MessageObject dataBlobResult = converter.unMarshall(receivedDataBlob, dataBlobLength);
			dataBlobResult.setTimestamp(System.currentTimeMillis());
			
			sumTransmissionTime += dataBlobResult.getTimestamp() - messageWithDataBlob.getTimestamp();
		}
		
		avgTransmissionTime = sumTransmissionTime/iterationAmount;
		System.out.println("Subtask 3) Client-" + id + " average transmission time of dataBlob with " + amountKibiByte + " kiB size: " + avgTransmissionTime + " ms, Sum: " + sumTransmissionTime + " ms");
		
	}

}
