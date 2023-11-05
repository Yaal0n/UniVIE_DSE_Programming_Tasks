package main;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientRequestHandler {
	private final int port = 1000;

	public byte[] sendRequest(byte[] requestData) {
		byte[] reply = null;
		try (Socket socket = new Socket("localhost", port); 
				OutputStream outStream = socket.getOutputStream();
				InputStream inStream = socket.getInputStream();
				DataOutputStream dataOutStream = new DataOutputStream(outStream);
				DataInputStream dataInStream = new DataInputStream(inStream)){
			dataOutStream.writeInt(requestData.length);
			dataOutStream.flush();
			dataOutStream.write(requestData);
			dataOutStream.flush();
			
			
			int replyLength = dataInStream.readInt();
			reply = new byte[replyLength];
			dataInStream.readFully(reply);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reply;
	}

}
