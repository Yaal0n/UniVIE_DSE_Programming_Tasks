package main;
public class Requestor {
	private ClientRequestHandler requestHandler = new ClientRequestHandler();

	public void firstUseCase(RequestMessage<LogEntry> logRequest) {
		try {
			byte[] requestData = logRequest.marshall();
			requestHandler.fireAndForget(requestData);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
}
