package clientSide;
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
	private final int tcpPort = 1254;

	public void sendWithUDP(byte[] requestData) {
		try (DatagramSocket udpSocket = new DatagramSocket()){
			InetAddress host = InetAddress.getByName("localhost");
			DatagramPacket request = new DatagramPacket(requestData, requestData.length, host, udpPort);
			udpSocket.send(request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public byte[] sendWithTCP(byte[] requestData) {
		byte[] serverResponse = null;
		try (Socket tcpSocket = new Socket("localhost", tcpPort);
				OutputStream outStream = tcpSocket.getOutputStream();
				InputStream inStream = tcpSocket.getInputStream();
				DataOutputStream dataOut = new DataOutputStream(outStream);
				DataInputStream dataIn = new DataInputStream(inStream);
				){
		
			dataOut.writeInt(requestData.length);
			dataOut.flush();
			dataOut.write(requestData);
			dataOut.flush();
			
			int receivedDataLength = dataIn.readInt();
			serverResponse = new byte[receivedDataLength];
			dataIn.readFully(serverResponse);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverResponse;
	}
	

}
