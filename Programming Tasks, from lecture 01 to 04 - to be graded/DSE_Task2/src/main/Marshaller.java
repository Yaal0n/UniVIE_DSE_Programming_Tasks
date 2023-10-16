package main;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Marshaller {
	
	public String marshallMessageObject(MessageObject message) {
	    String result = message.getSenderName() + "," + message.getNumber() + "," + message.getTimestamp();
	    
	    return result;
	}
	
	public MessageObject unMarshall(String message) {
		String[] attributes = message.split(",");
		
		int number = Integer.parseInt(attributes[1]);
		String senderName = attributes[0];
		long timeStamp = Long.parseLong(attributes[2]); 
				
		return new MessageObject(number, senderName, timeStamp);
	    
	}

}
