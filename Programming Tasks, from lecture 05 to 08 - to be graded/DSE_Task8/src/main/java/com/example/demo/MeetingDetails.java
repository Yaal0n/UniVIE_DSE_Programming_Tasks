package com.example.demo;


public class MeetingDetails {
	private String meetingID;
    private String startTime;
    private String finishTime;
    
    
    public String getMeetingID() {
		return meetingID;
	}

	public void setMeetingID(String meetingID) {
		this.meetingID = meetingID;
	}

	public String getFinishTime() {
		return finishTime;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public void setFinishTime(String finishTime) {
		this.finishTime = finishTime;
	}
    
}

