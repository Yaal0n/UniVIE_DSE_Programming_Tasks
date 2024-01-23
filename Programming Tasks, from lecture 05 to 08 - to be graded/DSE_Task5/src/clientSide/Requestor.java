package clientSide;

import java.util.Set;

import exceptions.RemotingError;
import helpers.IMarshall;
import helpers.KnownMethods;
import helpers.LogEntry;
import helpers.PollObject;
import helpers.RequestMessage;
import helpers.ResponseMessage;

public class Requestor {
	private ClientRequestHandler requestHandler = new ClientRequestHandler();
	private PollObject pollObject = null;

	public void firstUseCase(RequestMessage<LogEntry> logRequest) {
		try {
			byte[] requestData = logRequest.marshall();
			requestHandler.sendWithUDP(requestData);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean secondUseCase(RequestMessage<Integer> logRequest) {
		boolean removeSuccess = true;
		try {
			byte[] requestData = logRequest.marshall();
			byte[] receivedResponse = requestHandler.sendWithTCP(requestData);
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
                
                byte[] receivedResponse = requestHandler.sendWithTCP(requestData);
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

	public LogEntry[] fourthUseCase(String searchTerm) {
		RequestMessage<String> request = new RequestMessage<String>(KnownMethods.searchLogs, searchTerm);
		LogEntry[] result = null;
		
		try {
			byte[] requestData = request.marshall();
			byte[] response = requestHandler.sendWithTCP(requestData);
			ResponseMessage<LogEntry[]> serverResponse = IMarshall.unmarshall(response);
			result = serverResponse.getResponseData();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}
	
	
}
