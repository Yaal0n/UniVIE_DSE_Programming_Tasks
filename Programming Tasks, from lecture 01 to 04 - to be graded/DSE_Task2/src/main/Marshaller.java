package main;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class Marshaller {
	private int dataBlobLength = 1024*128;
	public byte[] marshallMessageObject(MessageObject message) {
	    String result = message.getSenderName() + "," + message.getNumber() + "," + message.getTimestamp();
	    System.out.println("Marshalling " + message + " into: " + result.getBytes());;
	    
	    byte[] messageData = result.getBytes(StandardCharsets.UTF_8);
	    byte[] marshalledDataBlob = message.getDataBlob();
	    
	    byte[] combinedData = new byte[messageData.length + marshalledDataBlob.length];
	    System.arraycopy(messageData, 0, combinedData, 0, messageData.length);
	    System.arraycopy(marshalledDataBlob, 0, combinedData, messageData.length, marshalledDataBlob.length);
	    System.out.println("messageDate size: " + messageData.length + " marshalledDataBlob size: " + marshalledDataBlob.length + ", combined: " + combinedData.length);
	    return combinedData;
	}
	
	public MessageObject unMarshall(byte[] messageData) {
	    String message = new String(messageData, 0, messageData.length - dataBlobLength, StandardCharsets.UTF_8);
	    byte[] dataBlob = Arrays.copyOfRange(messageData, messageData.length - dataBlobLength, messageData.length);

	    String attributes[] = message.split(",");

	    int number = Integer.parseInt(attributes[1]);
	    String senderName = attributes[0];
	    long timeStamp = Long.parseLong(attributes[2]);

	    return new MessageObject(number, senderName, timeStamp, dataBlob);
	}


}
