package clientSide;

import java.util.HashSet;
import java.util.Set;

import helpers.LogEntry;
import helpers.PollObject;
import helpers.SearchCallBackObject;

public class Client {
	private static ClientProxy clientProxy = new ClientProxy();
	private final static int logAmount = 10;
	
	public static void main(String[] args) {
		try {
			Set<LogEntry> logBulk = getLogBulk();
			for(LogEntry log:logBulk) {
				clientProxy.logSingleEntry(log);
			}
			
			Thread.sleep(500);
			
			boolean removeSuccess = clientProxy.removeOldLogs(logAmount/2);
			
			if(removeSuccess) {
				System.out.println("Received success removal of logs from server \n");
			} else {
				System.out.println("Received failed removal of logs from server \n");
			}
			
			
			clientProxy.addLogsInBulk(logBulk);
			
			PollObject statusBulkAdd = clientProxy.getPollObject();
			
			statusBulkAdd.waitForResult();
			
			System.out.println("Adding logBulk status: " + statusBulkAdd.getResult());
			
			String searchTerm = "BulkLog nr.6";
			
			SearchCallBackObject callback = new SearchCallBackObject() {
				@Override
				public void onResult(LogEntry[] result) {
					System.out.println("Callback received result! \n");
					for(LogEntry entry:result) {
						System.out.println("Callback searchresult: " + entry.toString());
					}
					System.out.println("\n");
				}
			};
			
			new Thread(() -> {
				LogEntry[] result = clientProxy.search(searchTerm);
		    	callback.onResult(result); 
			}).start();
			
			System.out.println("Asynchronous test");
			
			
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
