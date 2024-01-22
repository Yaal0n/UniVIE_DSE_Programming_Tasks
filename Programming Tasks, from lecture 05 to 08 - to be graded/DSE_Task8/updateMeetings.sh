curl -X POST http://localhost:8080/updateMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingID": "101", "meetingPurpose": "HRMeeting", "startTime": "10:00 AM", "finishTime": "11:00 AM"}'

curl -X POST http://localhost:8080/updateMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingID": "102", "meetingPurpose": "BookingMeeting", "startTime": "11:30 AM", "finishTime": "12:30 PM"}'

curl -X POST http://localhost:8080/updateMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingID": "103", "meetingPurpose": "SupervisorMeeting", "startTime": "02:00 PM", "finishTime": "03:00 PM"}'

curl -X POST http://localhost:8080/updateMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingID": "104", "meetingPurpose": "ShareholderMeeting", "startTime": "04:00 PM", "finishTime": "05:00 PM"}'

curl -X POST http://localhost:8080/updateMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingID": "105", "meetingPurpose": "BoardMeeting", "startTime": "09:00 AM", "finishTime": "10:00 AM"}'

curl -X POST http://localhost:8080/listAllMeetings \
