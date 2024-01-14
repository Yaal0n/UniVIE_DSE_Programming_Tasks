package main;

public interface ILoggingMethods {
	public void logSingleEntry(LogEntry log);
	public void removeOldLogs(int amountToRemove);
	public void addLogsInBulk(LogEntry[] logBulk);
	public LogEntry[] search(String searchTerm);
}
