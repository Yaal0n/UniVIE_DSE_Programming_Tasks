package main;

public class Client {
	static ClientProxy clientProxy = new ClientProxy();
	
	public static void main(String[] args) {
		try {
			LogEntry firstUseCaseLog = new LogEntry("Single LogEntry log");
			clientProxy.logSingleEntry(firstUseCaseLog);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
