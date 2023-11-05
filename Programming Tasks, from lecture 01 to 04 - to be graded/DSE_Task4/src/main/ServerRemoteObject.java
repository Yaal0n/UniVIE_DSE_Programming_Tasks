package main;
public class ServerRemoteObject implements IServerMethods{

	@Override
	public String hello(String greetingMessage) {
		String result = "Hello, " + greetingMessage + "!";
		return result;
	}

	@Override
	public String goodbye(String goodbyeMessage) {
		String result = goodbyeMessage + ", I'm afraid this is a farewell.";
		return result;
	}
}
