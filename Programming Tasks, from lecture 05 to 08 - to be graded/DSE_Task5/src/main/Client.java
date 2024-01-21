package main;

import java.util.HashSet;
import java.util.Set;

public class Client {
	private static ClientProxy clientProxy = new ClientProxy();
	private final static int logAmount = 10;
	
	public static void main(String[] args) {
		try {
			for(int i = 1; i <= logAmount; i++) {
				LogEntry firstUseCaseLog = new LogEntry("LogEntry number " + i);
				clientProxy.logSingleEntry(firstUseCaseLog);
			}
			
			Thread.sleep(500);
			boolean removeSuccess = clientProxy.removeOldLogs(logAmount/2);
			if(removeSuccess) {
				System.out.println("Received success removal of logs from server \n");
			} else {
				System.out.println("Received failed removal of logs from server \n");
			}
			
			Set<LogEntry> logBulk = getLogBulk();
			clientProxy.addLogsInBulk(logBulk);
			
			PollObject statusBulkAdd = clientProxy.getPollObject();
			
			statusBulkAdd.waitForResult();
			
			System.out.println("Adding logBulk status: " + statusBulkAdd.getResult());
	
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private static Set<LogEntry> getLogBulk() {
		Set<LogEntry> logBulk = new HashSet<LogEntry>();
		
 		for(int i = 1; i <= logAmount; i++) {
			LogEntry newLog = new LogEntry("BulkLog nr." + i);
			logBulk.add(newLog);			
		}
		return logBulk;
	}

}
