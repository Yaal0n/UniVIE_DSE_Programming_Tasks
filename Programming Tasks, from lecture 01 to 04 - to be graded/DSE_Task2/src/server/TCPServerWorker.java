package server;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import helpers.Marshaller;
import helpers.MessageObject;
import helpers.Subtasks;

public class TCPServerWorker implements Runnable, Subtasks {
	private Socket socket;
	Marshaller con = new Marshaller();
//	private OutputStream outputStream;
//	private InputStream inputStream;
	private DataOutputStream dataOutputStream;
	private DataInputStream dataInputStream;
	private int iterationAmount;
	private int id;
	
	public TCPServerWorker(Socket s1, int messageAmount, int serverID) throws IOException {
		socket = s1;
		iterationAmount = messageAmount;
		id = serverID;
	}

	@Override
	public void run() {
		try (InputStream inputStream = socket.getInputStream();
		        OutputStream outputStream = socket.getOutputStream();
		        DataOutputStream dataOut = new DataOutputStream(outputStream);
		        DataInputStream dataIn = new DataInputStream(inputStream);
			) {

			dataOutputStream = dataOut;
			dataInputStream = dataIn;

			subtask1();
			subtask2();
			subtask3();

			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void subtask1() throws IOException {
		int receivedM = dataInputStream.readInt();
		System.out.println("Subtask 1) Server received number to increment:  " + receivedM);
		receivedM++;
		dataOutputStream.writeInt(receivedM);
	}

	@Override
	public void subtask2() throws IOException {
		int dataLength = dataInputStream.readInt();
		int dataBlobSize = dataInputStream.readInt();
		byte[] receivedData = new byte[dataLength];
		dataInputStream.readFully(receivedData);
		MessageObject result = con.unMarshall(receivedData, dataBlobSize);
		System.out.println("Subtask 2) Server received: " + result);
		
		result.incrementNumber();
		
		dataOutputStream.writeInt(dataLength);
		dataOutputStream.flush();
		dataOutputStream.writeInt(dataBlobSize);
		dataOutputStream.write(con.marshallMessageObject(result));
		dataOutputStream.flush();
		
	}

	@Override
	public void subtask3() throws IOException {
		for(int i = 0; i < iterationAmount; i++) {
			int messageDataLength = dataInputStream.readInt();
			int dataBlobLength = dataInputStream.readInt();
			byte[] dataBlobReceived = new byte[messageDataLength];
			dataInputStream.readFully(dataBlobReceived);
			
//			System.out.println("3) Server received: " + dataBlobReceived);
			
			dataOutputStream.writeInt(dataBlobReceived.length);
			dataOutputStream.flush();
			dataOutputStream.writeInt(dataBlobLength);
			dataOutputStream.flush();
			dataOutputStream.write(dataBlobReceived);
			dataOutputStream.flush();
//			System.out.println("Server sent dataBlob back");	
		}
		
		System.out.println("Subtask 3) Server-" + id + " finished!");
		
	}

	
}
