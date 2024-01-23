package main;

import java.util.Set;

public class Invoker {
	private RemoteObject remoteObject = new RemoteObject();

	public void handleFirstuseCase(byte[] receivedMessage) throws Exception {
		RequestMessage<LogEntry> receivedRequest = IMarshall.unmarshall(receivedMessage);
		KnownMethods methodName = receivedRequest.getMethod();
		
		if(methodName == null) {
			throw new RemotingError("Received RequestMessage didn't contain any method name!");
		}
		
		LogEntry logToStore = receivedRequest.getRequestData();
		remoteObject.logSingleEntry(logToStore);	
	}

	public byte[] handleSecondUseCase(byte[] receivedMessage) throws Exception {
		RequestMessage<Integer> receivedRequest = IMarshall.unmarshall(receivedMessage);
		KnownMethods methodName = receivedRequest.getMethod();
		
		if(methodName == null) {
			throw new RemotingError("Received RequestMessage didn't contain any method name!");
		}
		
		int amountLogsToRemove = receivedRequest.getRequestData();
		boolean removeSuccess = remoteObject.removeOldLogs(amountLogsToRemove);
		
		ResponseMessage<Boolean> serverResponse = new ResponseMessage<>(removeSuccess);
		byte[] convertedResponse = serverResponse.marshall();
		
		return convertedResponse;
	}
	
	public byte[] handleThirdUseCase(byte[] receivedMessage) throws Exception {
		RequestMessage<Set<LogEntry>> logBulk = IMarshall.unmarshall(receivedMessage);
		KnownMethods methodName = logBulk.getMethod();
		
		if(methodName == null) {
			throw new RemotingError("Received RequestMessage didn't contain any method name!");
		}
		
		Set<LogEntry> logBulkToSave = logBulk.getRequestData();
		boolean successfullyAdded = remoteObject.addLogsInBulk(logBulkToSave);
		
		
		ResponseMessage<Boolean> serverResponse = new ResponseMessage<Boolean>(successfullyAdded);
		byte[] convertedResponse = serverResponse.marshall();
		
		return convertedResponse;
	}

	public byte[] handleFourthUseCase(byte[] receivedMessage) throws Exception {
		RequestMessage<String> request = IMarshall.unmarshall(receivedMessage);
		KnownMethods methodName = request.getMethod();
		
		if(methodName == null) {
			throw new RemotingError("Received RequestMessage didn't contain any method name!");
		}
		
		String searchTerm = request.getRequestData();
		LogEntry[] result = remoteObject.search(searchTerm);
		
		ResponseMessage<LogEntry[]> serverResponse = new ResponseMessage<LogEntry[]>(result);
		byte[] convertedResponse = serverResponse.marshall();
		
		return convertedResponse;
		
	}
	
	
}
