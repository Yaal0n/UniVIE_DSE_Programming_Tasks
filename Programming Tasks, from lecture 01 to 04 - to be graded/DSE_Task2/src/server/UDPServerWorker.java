package server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.ByteBuffer;


import helpers.Marshaller;
import helpers.MessageObject;
import helpers.Subtasks;

public class UDPServerWorker implements Runnable, Subtasks {
	private Marshaller converter = new Marshaller();
	private DatagramSocket socket;
	private int iterationAmount;
	private int id;
	private int integerInByte = 4;
	
	public UDPServerWorker(DatagramSocket s1, int messageAmount, int serverID) {
		socket = s1;
		iterationAmount = messageAmount;
		id = serverID;
	}

	@Override
	public void run() {
		try {
			subtask1();
			subtask2();
			subtask3();
			socket.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void subtask1() throws IOException {
		byte[] buffer = new byte[1000];
		DatagramPacket request = new DatagramPacket(buffer, buffer.length);
		socket.receive(request);
		
		int receivedNumber = ByteBuffer.wrap(request.getData()).getInt();
		System.out.println("Subtask 1) Server received: " + receivedNumber);
		receivedNumber++;
		
		byte[] replyNumber = ByteBuffer.allocate(integerInByte).putInt(receivedNumber).array();
		DatagramPacket reply = new DatagramPacket(replyNumber, replyNumber.length, request.getAddress(), request.getPort());
		socket.send(reply);
		
	}

	@Override
	public void subtask2() throws IOException {
		byte[] buffer = new byte[1000];
		DatagramPacket request = new DatagramPacket(buffer, buffer.length);
		
		socket.receive(request);
		int dataBlobSize = ByteBuffer.wrap(request.getData()).getInt();
		
		byte[] messageSize = new byte[1000];
		DatagramPacket messageSizeRequest = new DatagramPacket(messageSize, messageSize.length);
		socket.receive(messageSizeRequest);
		
		int messageObjectSize = ByteBuffer.wrap(messageSizeRequest.getData()).getInt();
		byte[] messageObject = new byte[messageObjectSize];
		DatagramPacket messageObjectRequest = new DatagramPacket(messageObject, messageObject.length);
		
		socket.receive(messageObjectRequest);
		MessageObject receivedMessageObject = converter.unMarshall(messageObject, dataBlobSize);
		receivedMessageObject.incrementNumber();
	
		byte[] incrementedMessageObject = converter.marshallMessageObject(receivedMessageObject);
		int incrementedMsgObjectSize = incrementedMessageObject.length;
		
		byte[] msgObjectSizeInfo = ByteBuffer.allocate(integerInByte).putInt(incrementedMsgObjectSize).array();
		DatagramPacket messageObjectSizeReply = new DatagramPacket(msgObjectSizeInfo, msgObjectSizeInfo.length, messageObjectRequest.getAddress(), messageObjectRequest.getPort());;
		socket.send(messageObjectSizeReply);	
		
		DatagramPacket mjObject = new DatagramPacket(incrementedMessageObject, incrementedMessageObject.length, messageObjectRequest.getAddress(), messageObjectRequest.getPort());
		socket.send(mjObject);
	}

	@Override
	public void subtask3() throws IOException {
		for(int i = 0; i < iterationAmount; i++) {
			byte[] messageObjectSize = new byte[1000];
			DatagramPacket sizeInfo = new DatagramPacket(messageObjectSize, messageObjectSize.length);
			socket.receive(sizeInfo);
			
			int messageObjectLength = ByteBuffer.wrap(sizeInfo.getData()).getInt();
			
			byte[] messageObject = new byte[messageObjectLength];
			DatagramPacket receivedMessageObject = new DatagramPacket(messageObject, messageObject.length, sizeInfo.getAddress(), sizeInfo.getPort());
			socket.receive(receivedMessageObject);
			
			socket.send(receivedMessageObject);
			
		}
		System.out.println("Subtask 3) Server-" + id + " finished!");
		
	}

}
