package main;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;

public class ClientRequestHandler {
	private final int udpPort = 1000;
	private final int tcpPort = 1001;

	public void fireAndForget(byte[] requestData) {
		try (DatagramSocket socket = new DatagramSocket()){
			InetAddress host = InetAddress.getByName("localhost");
			DatagramPacket request = new DatagramPacket(requestData, requestData.length, host, udpPort);
			socket.send(request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
