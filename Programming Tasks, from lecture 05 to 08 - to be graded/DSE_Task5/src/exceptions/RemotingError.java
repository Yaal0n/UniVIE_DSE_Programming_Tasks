package exceptions;

public class RemotingError extends Exception {
	public RemotingError() {
		super("Sending request gone wrong!");
	}
	
	public RemotingError(String exceptionDescription) {
		super(exceptionDescription);
	}

}
