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
	private int amountKibiByte = 128;
	
	public SimpleUDPClient(int messageAmount, int clientID) {
		iterationAmount = messageAmount;
		id = clientID;
		
	}
	
	@Override
	public void run() {
		try {
			socket = new DatagramSocket();
			subtask1();
//			subtask2();
//			subtask3();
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
		MessageObject clientMessage = new MessageObject(5, "UDP Client", amountKibiByte*kibiByte);
		byte[] messageObject = converter.marshallMessageObject(clientMessage);
		
		InetAddress host = InetAddress.getByName("localhost");
		DatagramPacket requestWithMessageObject = new DatagramPacket(messageObject, messageObject.length, host, port);
		socket.send(requestWithMessageObject);
		
		byte[] buffer = new byte[messageObject.length];
		DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
		socket.receive(reply);
		
		MessageObject receivedMessageObject = converter.unMarshall(buffer, amountKibiByte*kibiByte);
		System.out.println("Subtask  2) Client received: " + receivedMessageObject);
	}

	@Override
	public void subtask3() throws IOException {
		// TODO Auto-generated method stub
		
	}

}
