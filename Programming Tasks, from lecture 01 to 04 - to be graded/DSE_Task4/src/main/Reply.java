package main;

public class Reply {
	private String result;
	private ErrorCode errorCode;
	
	public Reply(String result, ErrorCode code) {
		this.result = result;
		errorCode = code;
	}

	public String getResult() {
		return result;
	}

	public ErrorCode getErrorCode() {
		return errorCode;
	}
	
	

}
