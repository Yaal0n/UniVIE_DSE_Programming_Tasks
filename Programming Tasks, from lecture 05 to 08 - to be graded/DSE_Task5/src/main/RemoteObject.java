package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

public class RemoteObject implements ILoggingMethods{
	private LogEntry[] storage = new LogEntry[0];
	private int nextEntryPointer = 0;
	private final int reserveDelayTime = 500;

	@Override
	public void logSingleEntry(LogEntry entry) {
		increaseLogStorage(1);
		storage[nextEntryPointer++] = entry;
		System.out.println(this.toString());
	}

	@Override
	public boolean removeOldLogs(int amountToRemove) {
		System.out.println("Removing logs \n");
	    if (amountToRemove <= 0 || amountToRemove > nextEntryPointer) {
	        return false; 
	    }

	    int preserveCount = nextEntryPointer - amountToRemove;

	    for (int i = 0; i < preserveCount; i++) {
	        storage[i] = storage[i + amountToRemove];
	    }

	    nextEntryPointer = preserveCount;

	    for (int i = preserveCount; i < storage.length; i++) {
	        storage[i] = null;
	    }
	    System.out.println("LogStorage after removal: " + this.toString());
	    return true;
	}

	@Override
	public boolean addLogsInBulk(Set<LogEntry> logBulk) {
		int previousSize = storage.length;
		increaseLogStorage(logBulk.size());
		for(LogEntry log:logBulk) {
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
		System.out.println("SEARCHING FOR LOGENTRIES");
		var matchingEntries = new ArrayList<>();

		for (int i = 0; i < nextEntryPointer; i++) {
			var logEntry = storage[i];
			if (logEntry.matchesSearchTerm(searchTerm)) {
				matchingEntries.add(logEntry);
			}
		}
		
		System.out.println("SEARCH RESULT SIZE: " + matchingEntries.size());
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