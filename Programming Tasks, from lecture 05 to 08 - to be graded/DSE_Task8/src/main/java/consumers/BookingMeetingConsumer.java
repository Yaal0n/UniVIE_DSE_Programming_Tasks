package consumers;

import org.springframework.stereotype.Component;

@Component
public class BookingMeetingConsumer implements IConsumer{

	@Override
	public void receiveMessage(String message) {
		System.out.println("Booking Meeting Consumer received notification: " + message + "\n");
		
	}

}
