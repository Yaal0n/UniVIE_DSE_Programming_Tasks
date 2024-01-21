package main;

import java.util.Set;

public class Requestor {
	private ClientRequestHandler requestHandler = new ClientRequestHandler();
	private PollObject pollObject = null;

	public void firstUseCase(RequestMessage<LogEntry> logRequest) {
		try {
			byte[] requestData = logRequest.marshall();
			requestHandler.fireAndForget(requestData);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean secondUseCase(RequestMessage<Integer> logRequest) {
		boolean removeSuccess = true;
		try {
			byte[] requestData = logRequest.marshall();
			byte[] receivedResponse = requestHandler.syncWithServer(requestData);
			ResponseMessage<Boolean> serverResponse = IMarshall.unmarshall(receivedResponse);
			removeSuccess = serverResponse.getResponseData();
			
			if(!removeSuccess) {
			   throw new RemotingError("Removing old logs failed!");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return removeSuccess;
	}
	
    public void thirdUseCase(RequestMessage<Set<LogEntry>> logBulk) {
        this.pollObject = new PollObject<Boolean>();
        new Thread(() -> {
            try {
                byte[] requestData = logBulk.marshall();
                
                byte[] receivedResponse = requestHandler.syncWithServer(requestData);
                ResponseMessage<Boolean> serverResponse = IMarshall.unmarshall(receivedResponse);
                boolean addBulkSuccess = serverResponse.getResponseData();
                
                pollObject.setResult(addBulkSuccess); 
            } catch (Exception e) {
                e.printStackTrace();
                pollObject.setResult(false); 
            }
        }).start();

        
    }

	public PollObject getPollObject() {
		return pollObject;
	}
	
	
}
