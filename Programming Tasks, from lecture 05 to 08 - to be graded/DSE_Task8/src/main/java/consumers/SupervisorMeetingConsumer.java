package consumers;

import org.springframework.stereotype.Component;

@Component
public class SupervisorMeetingConsumer implements IConsumer{

	@Override
	public void receiveMessage(String message) {
		System.out.println("Supervisor Meeting Consumer received notification: " + message + "\n");
		
	}

}
