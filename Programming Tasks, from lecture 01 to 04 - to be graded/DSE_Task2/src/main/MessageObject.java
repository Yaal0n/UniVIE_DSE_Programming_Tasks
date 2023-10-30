package main;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

public class MessageObject {
	private int number;
	private String senderName;
	private long timestamp;
	private byte[] dataBlob;
	
	
	public MessageObject(int numberToIncrement, String sender, long currentTime, int dataBlobSize) {
		number = numberToIncrement;
		senderName = sender;
		timestamp = currentTime;
		dataBlob = new byte[dataBlobSize];
		System.out.println("Datablobsize: " + dataBlobSize);
		Arrays.fill(dataBlob, (byte) 0);
		
	}
	
	public MessageObject(int numberToIncrement, String sender, int dataBlobSize) {
		this(numberToIncrement, sender, System.currentTimeMillis(), dataBlobSize);
	}
	
//	public MessageObject(int numberToIncrement, String sender, long time) {
//		this(numberToIncrement, sender, time, kibiByteInByte);
//	}
	
	public MessageObject(int numberToIncrement, String sender, long currentTime, byte[] newDataBlob) {
		number = numberToIncrement;
		senderName = sender;
		timestamp = currentTime;
		dataBlob = newDataBlob;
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
	
	public byte[] getDataBlob() {
		return dataBlob;
	}
	
	public void setTimestamp(long time) {
		timestamp = time;
	}

	@Override
	public String toString() {
		return "MessageObject [number=" + number + ", senderName=" + senderName + ", timestamp=" + timestamp + "]";
	}
	
	

}
