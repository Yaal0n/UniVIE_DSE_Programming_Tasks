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
		
		MessageObject messageObjectToIncrement = converter.unMarshall(buffer, )
		
	}

	@Override
	public void subtask3() throws IOException {
		// TODO Auto-generated method stub
		
	}

}
