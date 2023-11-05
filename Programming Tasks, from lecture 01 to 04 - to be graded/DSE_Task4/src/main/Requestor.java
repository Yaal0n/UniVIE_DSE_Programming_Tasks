package main;
public class Requestor {
	private ClientRequestHandler requestHandler = new ClientRequestHandler();
	private Marshaller converter = new Marshaller();
	
	public String receiveRequest(String methodName, String methodParameter) throws MethodNotFoundException {
		Request request = new Request(methodName, methodParameter);
		
		byte[] requestData = converter.marshallRequest(request);
		byte[] reply = requestHandler.sendRequest(requestData);
		Reply unmarshalledReply = converter.unmarshallReply(reply);
		
		if(unmarshalledReply.getErrorCode() == ErrorCode.FAIL) {
			throw new MethodNotFoundException();
		}
		
		return unmarshalledReply.getResult();
	}
}
