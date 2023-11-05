package main;

public class Client {
	static ClientProxy clientProxy = new ClientProxy();
	
	public static void main(String[] args) {
		try {
			System.out.println(clientProxy.hello("DSE"));
			System.out.println(clientProxy.goodbye("DSE"));
			clientProxy.doesntExistOnServer();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
