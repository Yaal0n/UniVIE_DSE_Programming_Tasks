package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class MeetingManager {
	 private Map<String, MeetingDetails> meetings = new HashMap<>();

	 public void createMeeting(MeetingDetails meetingDetails) {
		 meetings.put(meetingDetails.getMeetingID(), meetingDetails);
	 }

	 public MeetingDetails getMeeting(String meetingId) {
		 return meetings.get(meetingId);
	 }

	 public void updateMeeting(String meetingId, MeetingDetails meetingDetails) {
		 meetings.put(meetingId, meetingDetails);
	 }

}
