package consumers;

import org.springframework.stereotype.Component;

@Component
public class BoardMeetingConsumer implements IConsumer{

	@Override
	public void receiveMessage(String message) {
		System.out.println("Board Meeting Consumer received notification: " + message + "\n");
		
	}

}
