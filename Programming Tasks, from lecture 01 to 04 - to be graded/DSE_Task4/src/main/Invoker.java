package main;
import java.lang.reflect.Method;

public class Invoker {
	private Marshaller converter = new Marshaller();
	private ServerRemoteObject remoteObject = new ServerRemoteObject();

	public byte[] receiveRequest(byte[] receivedMessage) throws RemotingError {
		Request receivedRequest = converter.unMarshallRequest(receivedMessage);
		
		String methodName = receivedRequest.getMethodName();
		String message = receivedRequest.getMessage();
		
		Class<?>[] parameterTypes = new Class<?>[]{String.class};
		
		if(methodName.isBlank() || message.isBlank()) {
			throw new RemotingError();
		}
		
		Method method = null;
		
		Reply reply = null;
		
		try {
			method = remoteObject.getClass().getMethod(methodName, parameterTypes);
			

			String invokeResult = (String) method.invoke(remoteObject, message);
			reply = new Reply(invokeResult, ErrorCode.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if(method == null) {
			reply = new Reply("Method with given method name not found!", ErrorCode.FAIL);
		}
		
		
		return converter.marshallReply(reply);
	}

}
