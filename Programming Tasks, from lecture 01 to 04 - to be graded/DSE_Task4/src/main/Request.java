package main;

public class Request {
	private String methodName;
	private String message;
	
	public Request(String method, String parameter) {
		methodName = method;
		message = parameter;
	}
	
	public String getMethodName() {
		return methodName;
	}

	public String getMessage() {
		return message;
	}

}
