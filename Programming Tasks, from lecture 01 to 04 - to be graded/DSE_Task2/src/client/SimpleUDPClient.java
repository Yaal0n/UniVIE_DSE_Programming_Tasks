package client;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;

import helpers.Marshaller;
import helpers.MessageObject;
import helpers.Subtasks;

public class SimpleUDPClient implements Runnable, Subtasks{
	private Marshaller converter = new Marshaller();
	private static int port = 1254;
	private int iterationAmount;
	private int id;
	private int integerInByte = 4;
	private DatagramSocket socket;
	private int kibiByte = 1024;
	private int amountKibiByte = 1;
	
	public SimpleUDPClient(int messageAmount, int clientID) {
		iterationAmount = messageAmount;
		id = clientID;
		
	}
	
	@Override
	public void run() {
		try {
			socket = new DatagramSocket();
			subtask1();
			subtask2();
			subtask3();
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void subtask1() throws IOException {
		int numberToIncrement = 5;
		byte[] message = ByteBuffer.allocate(integerInByte).putInt(numberToIncrement).array();
		
		InetAddress host = InetAddress.getByName("localhost");
		DatagramPacket request = new DatagramPacket(message, message.length, host, port);
		socket.send(request);
		
		byte[] buffer = new byte[1000];
		DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
		socket.receive(reply);
		
		int receivedNumber = ByteBuffer.wrap(reply.getData()).getInt();
		System.out.println("Subtask 1) Client received: " + receivedNumber);
		
	}

	@Override
	public void subtask2() throws IOException {
		int dataBlobSize = amountKibiByte*kibiByte;
		byte[] dataBlobsizeMessage = ByteBuffer.allocate(integerInByte).putInt(dataBlobSize).array();
		
		InetAddress host = InetAddress.getByName("localhost");
		DatagramPacket blobSizeInfo = new DatagramPacket(dataBlobsizeMessage, dataBlobsizeMessage.length, host, port);
		socket.send(blobSizeInfo);
		
		System.out.println("Client sent blobsize");
		
		MessageObject clientMessage = new MessageObject(5, "UDP Client", amountKibiByte*kibiByte);
		byte[] messageObject = converter.marshallMessageObject(clientMessage);
		
		System.out.println("Cleitn sending mjobject size");
		byte[] messageObjectSize = ByteBuffer.allocate(integerInByte).putInt(messageObject.length).array();
		DatagramPacket mObjectSize = new DatagramPacket(messageObjectSize, messageObjectSize.length, host, port);
		socket.send(mObjectSize);
		
		System.out.println("Client send mjobect size:" + messageObjectSize.length);;
		
		DatagramPacket requestWithMessageObject = new DatagramPacket(messageObject, messageObject.length, host, port);
		socket.send(requestWithMessageObject);
		
		System.out.println("Client sent messageobject: " + messageObject.length);
		
		byte[] msgObjectSize = new byte[1000];
		DatagramPacket reply = new DatagramPacket(msgObjectSize, msgObjectSize.length);
		System.out.println("CLIENT KEMMA 1");
		
		socket.receive(reply);	

		System.out.println("CLIENT KEMMA 2");
		int size = ByteBuffer.wrap(reply.getData()).getInt();
		
		System.out.println("Client received messageobject");
		byte[] incrementedMsgObject = new byte[size];
		DatagramPacket incrMsgObject = new DatagramPacket(incrementedMsgObject, incrementedMsgObject.length);
		socket.receive(incrMsgObject);
		MessageObject receivedMessageObject = converter.unMarshall(incrementedMsgObject, amountKibiByte*kibiByte);
		
		System.out.println("Subtask  2) Client received: " + receivedMessageObject);
	}

	@Override
	public void subtask3() throws IOException {
		InetAddress host = InetAddress.getByName("localhost");
		double avgTransmissionTime = 0;
		double sumTransmissionTime = 0;
		
		for(int i = 0; i < iterationAmount; i++) {
			MessageObject messageWithBlob = new MessageObject(5, "UDP ClientDataBlob", System.currentTimeMillis(), amountKibiByte*kibiByte);
			byte[] messageObjectWithDataBlob = converter.marshallMessageObject(messageWithBlob);
			DatagramPacket packetWithMessageObject = new DatagramPacket(messageObjectWithDataBlob, messageObjectWithDataBlob.length, host, port);
		
			
			int messageObjectSize = messageObjectWithDataBlob.length;
			byte[] sizeInfo = ByteBuffer.allocate(integerInByte).putInt(messageObjectSize).array();
			DatagramPacket packetWithSizeInfo = new DatagramPacket(sizeInfo, sizeInfo.length, host, port);
		
			socket.send(packetWithSizeInfo);
			socket.send(packetWithMessageObject);
			
			byte[] receivedMessageObject = new byte[messageObjectSize];
			DatagramPacket messageObject = new DatagramPacket(receivedMessageObject, receivedMessageObject.length);
			socket.receive(messageObject);
			
			MessageObject mj = converter.unMarshall(receivedMessageObject, messageWithBlob.getDataBlobSize());
			mj.setTimestamp(System.currentTimeMillis());
			
			sumTransmissionTime += mj.getTimestamp() - messageWithBlob.getTimestamp();
		}
		avgTransmissionTime = sumTransmissionTime/iterationAmount;
		System.out.println("Subtask 3) Client-" + id + " average transmission time of dataBlob with " + amountKibiByte*kibiByte + " kiB size: " + avgTransmissionTime + " ms, Sum: " + sumTransmissionTime + " ms");
	}

}
