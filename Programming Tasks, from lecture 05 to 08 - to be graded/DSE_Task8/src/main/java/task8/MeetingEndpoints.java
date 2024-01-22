package task8;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeetingEndpoints {

    private final RabbitTemplate rabbitTemplate;
    private final MeetingManager meetingManager;

    public MeetingEndpoints(RabbitTemplate rabbitTemplate, MeetingManager manager) {
        this.rabbitTemplate = rabbitTemplate;
        meetingManager = manager;
    }
    
//    @PostMapping("/updateMeeting")
//    public String scheduleMeeting(@RequestBody MeetingDetails meetingDetails) {
//    	if(meetingManager.doesMeetingExist(meetingDetails.getMeetingID())) {
//    		meetingManager.updateMeeting(meetingDetails.getMeetingID(), meetingDetails);
//    	} else {
//    		return "Meeting with meetingID: " + meetingDetails.getMeetingID() + " not found! \n";
//    	}
//    	
//        String message = "ConsumerNotifaction: MeetingUpdate Meeting ID: " + meetingDetails.toString();
//        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, "notifactions", message);
//        return "Meeting with ID: " + meetingDetails.getMeetingID() + " updated! \n";
//    }
    
    @PostMapping("/updateMeeting")
    public String scheduleMeeting(@RequestBody MeetingDetails meetingDetails) {
        if(meetingManager.doesMeetingExist(meetingDetails.getMeetingID())) {
            meetingManager.updateMeeting(meetingDetails.getMeetingID(), meetingDetails);
        } else {
            return "Meeting with meetingID: " + meetingDetails.getMeetingID() + " not found! \n";
        }
        
        String routingKey = meetingDetails.getMeetingPurpose().toString();
        String message = "MeetingUpdate " + meetingDetails.toString();
        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, routingKey, message);
        return "Meeting with ID: " + meetingDetails.getMeetingID() + " updated! \n";
    }

    
//    @PostMapping("/createMeeting")
//    public String createMeeting(@RequestBody MeetingDetails meetingDetails) {
//    	if(meetingManager.doesMeetingExist(meetingDetails.getMeetingID())) {
//    		return "Meeting already exists! \n";
//    	}
//    	
//    	meetingManager.createMeeting(meetingDetails);
//        String message = "ConsumerNotifaction: New meeting created: " + meetingDetails.toString();
//        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, "notifactions", message);
//        return "Meeting created! \n";
//    }
    
    @PostMapping("/createMeeting")
    public String createMeeting(@RequestBody MeetingDetails meetingDetails) {
        if(meetingManager.doesMeetingExist(meetingDetails.getMeetingID())) {
            return "Meeting already exists! \n";
        }
        
        meetingManager.createMeeting(meetingDetails);
        String routingKey = meetingDetails.getMeetingPurpose().toString();
        String message = "New meeting created: " + meetingDetails.toString();
        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, routingKey, message);
        return "Meeting created! \n";
    }
    
    @PostMapping("/listAllMeetings")
    public String listAllMeetings() {
    	return meetingManager.getMeetingsOverview();
    }
    
    
//    private void notifyCorrectConsumer(EMeetingPurpose meetingPurpose) {
//    	switch (meetingPurpose) {
//		case HRMeeting:
//			rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, "");
//			break;
//		case BookingMeeting:
//			
//			break;
//		case SupervisorMeeting:
//			
//			break;	
//		case ShareholderMeeting:
//			
//			break;
//		case BoardMeeting:
//			
//			break;
//		}
//    }
}
