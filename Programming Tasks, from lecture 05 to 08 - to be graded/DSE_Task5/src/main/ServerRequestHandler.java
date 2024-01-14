package main;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerRequestHandler {
	private final static int udpPort = 1000;
	private final static int tcpPort = 1001;

	public static void main(String[] args) throws RemotingError, MethodNotFoundException {
		Invoker invoker = new Invoker();
		ServerSocket serverSocket = null;
		
		try {
			serverSocket = new ServerSocket(tcpPort);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		while(true) {
			try (Socket requestSocket = serverSocket.accept();
					OutputStream outStream = requestSocket.getOutputStream();
					InputStream inStream = requestSocket.getInputStream();
					DataOutputStream dataOutStream = new DataOutputStream(outStream);
					DataInputStream dataInStream = new DataInputStream(inStream);
					){
				int dataLength = dataInStream.readInt();
				byte[] receivedMessage = new byte[dataLength];
				dataInStream.readFully(receivedMessage);
				
				byte[] reply = invoker.receiveRequest(receivedMessage);
				int replyLength = reply.length;
				
				dataOutStream.writeInt(replyLength);
				dataOutStream.flush();
				dataOutStream.write(reply);
				dataOutStream.flush();
				
				System.out.println("Server sends: " + new String(reply) + " bytes: " + reply);
			} catch (Exception e) {
				e.printStackTrace();
			} 
		}
		
	}
	
	public void handleFireAndForget() {
		
	}
		

}
