package serverSide;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

import exceptions.MethodNotFoundException;
import exceptions.RemotingError;


public class ServerRequestHandler {
	private final static int udpPort = 1000;
	private final static int tcpPort = 1254;
	private final static Invoker invoker = new Invoker();
	private final static int amountLogsToStore = 10;

	public static void main(String[] args) throws RemotingError, MethodNotFoundException {
		try (DatagramSocket udpSocket = new DatagramSocket(udpPort)){
			for(int i = 0; i < amountLogsToStore; i++) {
				handleFireAndForget(udpSocket);	
			}
		} catch (SocketException e) {
			e.printStackTrace();
		}
		
		ServerSocket tcpSocket = null;
		try {
			tcpSocket = new ServerSocket(tcpPort);
			handleSyncWithServer(tcpSocket.accept());
			handlePolling(tcpSocket.accept());
			handleCallbackRequest(tcpSocket.accept());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	private static void handlePolling(Socket requestSocket) {
		try(OutputStream outStream = requestSocket.getOutputStream();
				InputStream inStream = requestSocket.getInputStream();
				DataOutputStream dataOutStream = new DataOutputStream(outStream);
				DataInputStream dataInStream = new DataInputStream(inStream);
				){
	
			int dataLength = dataInStream.readInt();
			byte[] receivedMessage = new byte[dataLength];
			dataInStream.readFully(receivedMessage);
			
			byte[] response = invoker.handleThirdUseCase(receivedMessage);
			dataOutStream.writeInt(response.length);
			dataOutStream.flush();
			dataOutStream.write(response);
			dataOutStream.flush();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}


	private static void handleFireAndForget(DatagramSocket udpSocket) {
		try {
			byte[] requestBuffer = new byte[1000];
			DatagramPacket request = new DatagramPacket(requestBuffer, requestBuffer.length);
			udpSocket.receive(request);
			
			invoker.handleFirstuseCase(requestBuffer);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	private static void handleSyncWithServer(Socket requestSocket) {
		try(OutputStream outStream = requestSocket.getOutputStream();
				InputStream inStream = requestSocket.getInputStream();
				DataOutputStream dataOutStream = new DataOutputStream(outStream);
				DataInputStream dataInStream = new DataInputStream(inStream);
				){
	
			int dataLength = dataInStream.readInt();
			byte[] receivedMessage = new byte[dataLength];
			dataInStream.readFully(receivedMessage);
			
			byte[] response = invoker.handleSecondUseCase(receivedMessage);
			dataOutStream.writeInt(response.length);
			dataOutStream.flush();
			dataOutStream.write(response);
			dataOutStream.flush();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}			
	}
	
	private static void handleCallbackRequest(Socket requestSocket) {
		try(OutputStream outStream = requestSocket.getOutputStream();
				InputStream inStream = requestSocket.getInputStream();
				DataOutputStream dataOutStream = new DataOutputStream(outStream);
				DataInputStream dataInStream = new DataInputStream(inStream);
				){
	
			int dataLength = dataInStream.readInt();
			byte[] receivedMessage = new byte[dataLength];
			dataInStream.readFully(receivedMessage);
			
			byte[] response = invoker.handleFourthUseCase(receivedMessage);
			dataOutStream.writeInt(response.length);
			dataOutStream.flush();
			dataOutStream.write(response);
			dataOutStream.flush();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}
		

}
