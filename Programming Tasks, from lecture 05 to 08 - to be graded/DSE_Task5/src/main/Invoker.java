package main;


public class Invoker {
	private RemoteObject remoteObject = new RemoteObject();

	public void receiveRequest(byte[] receivedMessage) throws Exception {
		RequestMessage<LogEntry> receivedRequest = IMarshall.unmarshall(receivedMessage);
		KnownMethods methodName = receivedRequest.getMethod();
		
		if(methodName == null) {
			throw new RemotingError("Received RequestMessage didn't contain any method name!");
		}
		System.out.println("Calling invoker");
		switch (methodName) {
		case singleLog:
			LogEntry logToStore = receivedRequest.getRequestData();
			remoteObject.logSingleEntry(logToStore);
			break;
		default:
			break;
		}
		LogEntry logToStore = receivedRequest.getRequestData();
		
		
	}

}
