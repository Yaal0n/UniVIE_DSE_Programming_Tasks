package server;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import helpers.MeetingDetails;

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
	 
	 public boolean doesMeetingExist(String meetingID) {
		 return meetings.containsKey(meetingID);
	 }

	 public String getMeetingsOverview() {
		 String result = "";
		 
		 for(Map.Entry<String, MeetingDetails> meeting:meetings.entrySet()) {
			 result += meeting.getValue().toString() + "\n";
		 }
		 
		 return result;
	 } 
}
