package main;

public class LogEntry implements IMarshall{
	private final String logEntry;

	@Override
	public String toString() {
		return "logEntry=" + logEntry;
	}

	public LogEntry(String logEntry) {
		super();
		assert (logEntry != null);
		this.logEntry = logEntry;
	}

	public String getLogEntry() {
		return logEntry;
	}

	public boolean matchesSearchTerm(String searchTerm) {
		System.out.println("LOG ENTRY SEARCHTERM: " + searchTerm);
		return logEntry.contains(searchTerm);
	}
}