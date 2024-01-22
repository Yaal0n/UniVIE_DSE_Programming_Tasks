package consumers;

import org.springframework.stereotype.Component;

@Component
public class HRMeetingConsumer implements IConsumer{

	@Override
	public void receiveMessage(String message) {
		System.out.println("HR Meeting Consumer received notification: " + message + "\n");
		
	}

}
