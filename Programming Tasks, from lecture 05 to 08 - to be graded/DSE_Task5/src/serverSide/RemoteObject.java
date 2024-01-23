package serverSide;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

import helpers.ILoggingMethods;
import helpers.LogEntry;

public class RemoteObject implements ILoggingMethods{
	private LogEntry[] storage = new LogEntry[0];
	private int nextEntryPointer = 0;
	private final int reserveDelayTime = 500;

	@Override
	public void logSingleEntry(LogEntry entry) {
		increaseLogStorage(1);
		storage[nextEntryPointer++] = entry;
		System.out.println("Current LogStorage: " + this.toString());
	}
	
	@Override
	public boolean removeOldLogs(int amountToRemove) {
	    System.out.println("\n Removing logs \n");
	    if (amountToRemove <= 0 || amountToRemove > nextEntryPointer) {
	        return false;
	    }

	    int preserveCount = nextEntryPointer - amountToRemove;

	    LogEntry[] newStorage = new LogEntry[preserveCount];

	    System.arraycopy(storage, amountToRemove, newStorage, 0, preserveCount);

	    storage = newStorage;
	    nextEntryPointer = preserveCount;

	    System.out.println("LogStorage after removal: " + this.toString());
	    return true;
	}


	@Override
	public boolean addLogsInBulk(Set<LogEntry> logBulk) {
		System.out.println("Adding logs in bulk \n");
		
		int previousSize = storage.length;
		
		for(LogEntry log:logBulk) {
			increaseLogStorage(1);
			logSingleEntry(log);
			imitateReserveDelay();
		}
		
		int sizeAfterAdd = storage.length;
		
		return sizeAfterAdd > previousSize;
	}

	private void imitateReserveDelay() {
		try {
			Thread.sleep(reserveDelayTime);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public LogEntry[] search(String searchTerm) {
		var matchingEntries = new ArrayList<>();

		for (int i = 0; i < nextEntryPointer; i++) {
			var logEntry = storage[i];
			if (logEntry.matchesSearchTerm(searchTerm)) {
				matchingEntries.add(logEntry);
			}
		}
		
		return matchingEntries.toArray(new LogEntry[matchingEntries.size()]);
	}

	private int increaseLogStorage(int increaseBy) {

		int oldStorageSpace = storage.length;
		int newStorageSpace = nextEntryPointer + increaseBy;

		if (oldStorageSpace >= newStorageSpace) {
			return 0;
		}

		var newStorage = new LogEntry[newStorageSpace];

		for (int i = 0; i < storage.length; i++) {
			newStorage[i] = storage[i];
		}

		this.storage = newStorage;
		return newStorageSpace - oldStorageSpace;
	}

	@Override
	public String toString() {
		return "Stored=" + Arrays.toString(storage) + ", nextEntryPointer=" + nextEntryPointer;
	}
}