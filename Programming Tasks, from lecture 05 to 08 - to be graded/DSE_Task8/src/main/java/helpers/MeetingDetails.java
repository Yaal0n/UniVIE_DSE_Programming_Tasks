package helpers;

public class MeetingDetails {
	private EMeetingPurpose meetingPurpose;
	private String meetingID;
    private String startTime;
    private String finishTime;
    
    
    public EMeetingPurpose getMeetingPurpose() {
		return meetingPurpose;
	}

	public void setMeetingPurpose(EMeetingPurpose meetingPurpose) {
		this.meetingPurpose = meetingPurpose;
	}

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

	@Override
	public String toString() {
		return "MeetingDetails [meetingPurpose=" + meetingPurpose.toString() + ", meetingID=" + meetingID + ", startTime=" + startTime + ", finishTime=" + finishTime
				+ "]";
	}
	
	
    
}

