package main;


import java.io.DataInputStream;
import java.io.DataOutputStream;

import java.io.InputStream;

import java.io.OutputStream;

import java.net.Socket;

public class SimpleTCPClient implements Runnable{
	private static int port = 1254;
	private int kibiByte = 1024;
	private int amountKibiByte = 128;
	private Marshaller converter = new Marshaller();
	private int iterationAmount;
	private int id; 
	
	public SimpleTCPClient(int messageAmount, int clientID) {
		iterationAmount = messageAmount;
		id = clientID;
	}
	@Override
	public void run() {
		try (Socket localHostSocket = new Socket("localhost", port);
				OutputStream outputStream = localHostSocket.getOutputStream();	
				DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
				InputStream inputStream = localHostSocket.getInputStream();
				DataInputStream dataInputStream = new DataInputStream(inputStream); 
			) {
			 
			// 1) 
			
			dataOutputStream.writeInt(100);
			System.out.println("Subtask 1) Client received: " + dataInputStream.readInt());

			
			// 2)
			
			MessageObject clientMessage = new MessageObject(5, "Client", amountKibiByte*kibiByte);
			byte[] marshalledMessage = converter.marshallMessageObject(clientMessage);
			dataOutputStream.writeInt(marshalledMessage.length);
			dataOutputStream.flush();
			dataOutputStream.writeInt(clientMessage.getDataBlobSize());
			dataOutputStream.flush();
			dataOutputStream.write(marshalledMessage);
			dataOutputStream.flush();
			
			//receiving message
			int receivedDataLength = dataInputStream.readInt();
			int receivedDataBlobSize = dataInputStream.readInt();
			byte[] received = new byte[receivedDataLength];
			dataInputStream.readFully(received);
			MessageObject mObj = converter.unMarshall(received, receivedDataBlobSize);
			
			System.out.println("Subtask 2) Client received: " + mObj);
			
			
			// 3)
			
			double avgTransmissionTime = 0;
			double sumTransmissionTime = 0;
			
			for(int i = 0; i < iterationAmount; i++) {
				MessageObject messageWithDataBlob = new MessageObject(5, "ClientDataBlob", System.currentTimeMillis(), amountKibiByte*kibiByte);
				byte[] marshalledMessageWithDataBlob = converter.marshallMessageObject(messageWithDataBlob);
				
				dataOutputStream.writeInt(marshalledMessageWithDataBlob.length);
				dataOutputStream.flush();
				dataOutputStream.writeInt(messageWithDataBlob.getDataBlobSize());
				dataOutputStream.flush();
				dataOutputStream.write(marshalledMessageWithDataBlob);
				dataOutputStream.flush();
				
//				System.out.println("3) Client sent: " + marshalledMessageWithDataBlob);
				
				int dataLength = dataInputStream.readInt();
				int dataBlobLength = dataInputStream.readInt();
				byte[] receivedDataBlob = new byte[dataLength];
				dataInputStream.readFully(receivedDataBlob);
				
				MessageObject dataBlobResult = converter.unMarshall(receivedDataBlob, dataBlobLength);
				dataBlobResult.setTimestamp(System.currentTimeMillis());
				
//				System.out.println("1st timestamp: " + dataBlobResult.getTimestamp() + ", 2nd timestamp: " + messageWithDataBlob.getTimestamp());
//				System.out.println("Timestamp difference: " + (dataBlobResult.getTimestamp() - messageWithDataBlob.getTimestamp()));
				
				sumTransmissionTime += dataBlobResult.getTimestamp() - messageWithDataBlob.getTimestamp();
			}
			
			avgTransmissionTime = sumTransmissionTime/1000;
			System.out.println("Subtask 3) Client-" + id + " average transmission time of dataBlob with " + amountKibiByte + " kiB size: " + avgTransmissionTime + " ms, Sum: " + sumTransmissionTime + " ms");
	
		} catch (Exception e) {
			e.printStackTrace();
		}
				
	}

}
