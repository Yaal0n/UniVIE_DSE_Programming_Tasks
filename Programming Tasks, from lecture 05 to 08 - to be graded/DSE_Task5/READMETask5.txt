Use-Case to Asynchronous pattern mapping:
First Use-Case : Fire and forget (UDP)
Second Use-Case : Sync with server (TCP)
Third Use-Case: Poll object (TCP)
Fourth Use-Case: Result callback (TCP)

Code explanation:
In line 17 of Client.java I added "Thread.sleep(500)" due to the reason, that the server hasn't established an UDP socket yet, but the client already sends an invocation (2nd use-case) to the server.

In line 30 and line 32 of Client.java I get the pollObject from the Requestor, the Requestor creates the pollObject and handles the invocation in a separate thread, where the removing of old logs and setting the removal status occurs.
After getting the PollObject from the requestor, the client executes pollObject.waitForResult(), this is a synchronous way of handling the asynchronous invocation, because the client waits until the result gets set.
In the lecture materials the client actively polls the pollobject with isResultAvailable() but I handled that with a waitForResult() method in the pollObject, as this was a more elegant solution in my opinion.

For the callback object pattern, the client creates a callbackObject, and lets a separate thread handle the invocation and setting the callbackObject result. As soon as the result is set, the callbackObject prints out the found log(s).

Additionally I added a "System.out.println("Asynchronous test");" in line 54 of Client.java to demonstrate that the client continues execution and gets "notified" by the callbackObject afterwards.