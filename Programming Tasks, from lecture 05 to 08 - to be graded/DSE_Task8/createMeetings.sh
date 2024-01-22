curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "HRMeeting", "meetingID": "123", "startTime": "12:00 AM", "finishTime": "11:00 AM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "HRMeeting", "meetingID": "101", "startTime": "09:00 AM", "finishTime": "10:00 AM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "BookingMeeting", "meetingID": "102", "startTime": "10:30 AM", "finishTime": "11:30 AM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "SupervisorMeeting", "meetingID": "103", "startTime": "01:00 PM", "finishTime": "02:00 PM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "ShareholderMeeting", "meetingID": "104", "startTime": "03:00 PM", "finishTime": "04:00 PM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "BoardMeeting", "meetingID": "105", "startTime": "08:00 AM", "finishTime": "09:00 AM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "HRMeeting", "meetingID": "106", "startTime": "02:00 PM", "finishTime": "03:00 PM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "BookingMeeting", "meetingID": "107", "startTime": "11:00 AM", "finishTime": "12:00 PM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "SupervisorMeeting", "meetingID": "108", "startTime": "04:00 PM", "finishTime": "05:00 PM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "ShareholderMeeting", "meetingID": "109", "startTime": "10:00 AM", "finishTime": "11:00 AM"}'

curl -X POST http://localhost:8080/createMeeting \
-H 'Content-Type: application/json' \
-d '{"meetingPurpose": "BoardMeeting", "meetingID": "110", "startTime": "03:30 PM", "finishTime": "04:30 PM"}'

curl -X POST http://localhost:8080/listAllMeetings \