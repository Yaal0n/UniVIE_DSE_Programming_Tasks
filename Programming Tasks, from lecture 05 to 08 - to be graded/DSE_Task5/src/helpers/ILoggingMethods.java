package helpers;

import java.util.Set;

public interface ILoggingMethods {
	public void logSingleEntry(LogEntry log);
	public boolean removeOldLogs(int amountToRemove);
	public boolean addLogsInBulk(Set<LogEntry> logBulk);
	public LogEntry[] search(String searchTerm);
}
