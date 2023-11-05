package main;

public class ClientProxy implements IServerMethods{
	private Requestor requestor = new Requestor();
	private final String helloMethodName = "hello";
	private final String goodbyeMethodName = "goodbye";

	@Override
	public String hello(String greetingMessage) throws MethodNotFoundException {
		return requestor.receiveRequest(helloMethodName, greetingMessage);
	}

	@Override
	public String goodbye(String goodbyeMessage) throws MethodNotFoundException {
		return requestor.receiveRequest(goodbyeMethodName, goodbyeMessage);
	}
	
	public String doesntExistOnServer() throws MethodNotFoundException {
		return requestor.receiveRequest("Nonexistent", "test");
	}

}
