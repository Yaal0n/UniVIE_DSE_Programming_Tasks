package main;

public interface IServerMethods {
	
	public String hello(String greetingMessage) throws MethodNotFoundException;
	public String goodbye(String goodbyeMessage) throws MethodNotFoundException;
}
