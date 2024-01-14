package main;

public class ClientProxy implements ILoggingMethods{
	private Requestor requestor = new Requestor();

	@Override
	public void logSingleEntry(LogEntry log) {
		RequestMessage<LogEntry> logRequest = new RequestMessage<>(KnownMethods.singleLog, log);
		requestor.firstUseCase(logRequest);	
	}

	@Override
	public void removeOldLogs(int amountToRemove) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void addLogsInBulk(LogEntry[] logBulk) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public LogEntry[] search(String searchTerm) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
