package consumers;

import org.springframework.stereotype.Component;

@Component
public class ShareholderMeetingConsumer implements IConsumer{

	@Override
	public void receiveMessage(String message) {
		System.out.println("Shareholder Meeting Consumer received notification: " + message + "\n");
		
	}

}
