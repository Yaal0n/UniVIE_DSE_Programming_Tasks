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
//			reiceiveMessageObject();
			subtask1();
			subtask2();
			subtask3();
			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void reiceiveMessageObject() throws IOException{
		byte[] buffer = new byte[1000];
		
		while(true) {
			DatagramPacket request = new DatagramPacket(buffer, buffer.length);
			socket.receive(request);
			
			DatagramPacket reply = new DatagramPacket(request.getData(), request.getLength(), request.getAddress(), request.getPort());
			socket.send(reply);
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
		
		System.out.println("Server received blobsize: " + dataBlobSize);
		
		byte[] messageSize = new byte[1000];
		DatagramPacket messageSizeRequest = new DatagramPacket(messageSize, messageSize.length);
		socket.receive(messageSizeRequest);
		
		int messageObjectSize = ByteBuffer.wrap(messageSizeRequest.getData()).getInt();
		
		byte[] messageObject = new byte[messageObjectSize];
		DatagramPacket messageObjectRequest = new DatagramPacket(messageObject, messageObject.length);
		socket.receive(messageObjectRequest);
		
		
		MessageObject receivedMessageObject = converter.unMarshall(messageObject, dataBlobSize);
		System.out.println("Subtask 2) Server received: " + receivedMessageObject);
		receivedMessageObject.incrementNumber();
		
		System.out.println("Kummts do her");
		
		byte[] incrementedMessageObject = converter.marshallMessageObject(receivedMessageObject);
		int incrementedMsgObjectSize = incrementedMessageObject.length;
		
		System.out.println("SÖRAVS SIZE: " + incrementedMsgObjectSize);
		byte[] msgObjectSizeInfo = ByteBuffer.allocate(integerInByte).putInt(incrementedMsgObjectSize).array();
        System.out.println("msgobjectsizeinfo: " + msgObjectSizeInfo.length);
		DatagramPacket messageObjectSizeReply = new DatagramPacket(msgObjectSizeInfo, msgObjectSizeInfo.length, messageObjectRequest.getAddress(), messageObjectRequest.getPort());;
		System.out.println("kurz vorm senden da server");
		
		
		socket.send(messageObjectSizeReply);	
		
		DatagramPacket mjObject = new DatagramPacket(incrementedMessageObject, incrementedMessageObject.length, messageObjectRequest.getAddress(), messageObjectRequest.getPort());
		socket.send(mjObject);
		System.out.println("kurz vorm senden da server2");
//		
		System.out.println("Server sent incremented messageobject");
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
		
	}

}
