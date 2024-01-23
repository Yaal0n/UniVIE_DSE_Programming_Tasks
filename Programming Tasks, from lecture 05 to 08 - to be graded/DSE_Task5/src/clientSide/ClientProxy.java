package clientSide;

import java.util.Set;

import helpers.ILoggingMethods;
import helpers.KnownMethods;
import helpers.LogEntry;
import helpers.PollObject;
import helpers.RequestMessage;

public class ClientProxy implements ILoggingMethods{
	private Requestor requestor = new Requestor();

	@Override
	public void logSingleEntry(LogEntry log) {
		RequestMessage<LogEntry> logRequest = new RequestMessage<>(KnownMethods.singleLog, log);
		requestor.firstUseCase(logRequest);	
	}

	@Override
	public boolean removeOldLogs(int amountToRemove) {
		RequestMessage<Integer> logRequest = new RequestMessage<>(KnownMethods.removeOldLogs, amountToRemove);
		return requestor.secondUseCase(logRequest);
	}

	@Override
	public boolean addLogsInBulk(Set<LogEntry> logBulk) {
		RequestMessage<Set<LogEntry>> logRequest = new RequestMessage<Set<LogEntry>>(KnownMethods.addLogsInBulk, logBulk);
		requestor.thirdUseCase(logRequest);
		return false;
	}

	@Override
	public LogEntry[] search(String searchTerm) {
		return requestor.fourthUseCase(searchTerm);
	}
	
	public PollObject getPollObject() {
		return requestor.getPollObject();
	}
	
	
}
