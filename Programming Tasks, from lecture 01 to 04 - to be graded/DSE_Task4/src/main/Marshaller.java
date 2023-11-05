package main;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;



public class Marshaller {
	public byte[] marshallRequest(Request request) {
		String methodName = request.getMethodName();
		String message = request.getMessage();
		String marshalledMessage = methodName + ";;" + message;
		
		return marshalledMessage.getBytes(StandardCharsets.UTF_8);
	}
	
	public Request unMarshallRequest(byte[] messageData) {
		String[] receiviedMessage = new String(messageData).split(";;");
		
		String methodName = receiviedMessage[0];
		String message = receiviedMessage[1];
		
		return new Request(methodName, message);
	}
	
	public byte[] marshallString(String message) {
		return message.getBytes(StandardCharsets.UTF_8);
	}
	
	public Reply unmarshallReply(byte[] reply) {
		String[] unpackedReply = new String(reply).split(";;");
		String message = unpackedReply[0];
		ErrorCode errorCode = ErrorCode.valueOf(unpackedReply[1]);
		
		Reply unMarshalledReply = new Reply(message, errorCode);
		
		return unMarshalledReply;
	}

	public byte[] marshallReply(Reply reply) {
		String message = reply.getResult();
		String errorCode = reply.getErrorCode().toString();
		String marshalledReply = message + ";;" + errorCode;
		
		return marshalledReply.getBytes(StandardCharsets.UTF_8);
	}

}
