To test the application:
	1. start rabbitMQ server (I did it without docker, by simply running rabbitmq-server in the terminal)
	2. start java application (MessagingRabbitMQApplication)
	3. execute createMeetings.sh (tested on macOS, contains curl commands to test createMeeting endpoint)
	4. after executing createMeetings.sh all meetings are in the response/terminal
	5. execute updateMeetings.sh (tested on macOS, contains curl commands to test updateMeeting endpoint)
	6. after executing updateMeetings all meetings are in the response/terminal
	7. check eclipse terminal => different consumers print the notifications they received => E.g.: BoardMeetingConsumer only receives notification/message when boardMeeting is created/updated

I had to add execute permissions to both .sh files with "chmod +x updateMeetings.sh", also added screenshots of the single steps for further clarification.

