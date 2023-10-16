package main;

import java.io.Serializable;
import java.util.Date;

public class MessageObject {
	private int number;
	private String senderName;
	private long timestamp;
	
	public MessageObject(int numberToIncrement, String sender, long currentTime) {
		number = numberToIncrement;
		senderName = sender;
		timestamp = currentTime;
	}
	
	public MessageObject(int numberToIncrement, String sender) {
		this(numberToIncrement, sender, System.currentTimeMillis());
	}
	
	public void incrementNumber() {
		number++;
	}

	public int getNumber() {
		return number;
	}
	
	public String getSenderName() {
		return senderName;
	}
	
	public long getTimestamp() {
		return timestamp;
	}

	@Override
	public String toString() {
		return "MessageObject [number=" + number + ", senderName=" + senderName + ", timestamp=" + timestamp + "]";
	}
	
	

}
