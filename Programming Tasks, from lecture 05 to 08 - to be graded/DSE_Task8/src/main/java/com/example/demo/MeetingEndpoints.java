package com.example.demo;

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
    
    @PostMapping("/updatemeeting")
    public String scheduleMeeting(@RequestBody MeetingDetails meetingDetails) {
    	meetingManager.createMeeting(meetingDetails);
        String message = "ConsumerNotifaction: MeetingUpdate Meeting ID: " + meetingDetails.getMeetingID() +
                         ", New meeting time: Start - " + meetingDetails.getStartTime() +
                         ", End - " + meetingDetails.getFinishTime();
        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, "notifactions", message);
        return "Meeting with ID: " + meetingDetails.getMeetingID() + " updated!";
    }

    
    @PostMapping("/createMeeting")
    public String createMeeting(@RequestBody MeetingDetails meetingDetails) {
    	meetingManager.updateMeeting(meetingDetails.getMeetingID(), meetingDetails);
        String message = "ConsumerNotifaction: New meeting created: Start - " + meetingDetails.getStartTime() + ", End - " + meetingDetails.getFinishTime();
        rabbitTemplate.convertAndSend(MessagingRabbitMQApplication.topicExchangeName, "notifactions", message);
        return "Meeting created!";
    }
}
