package task8;


import java.util.concurrent.CountDownLatch;
import org.springframework.stereotype.Component;

@Component
public interface IConsumer {

//  private CountDownLatch latch = new CountDownLatch(2);

  public void receiveMessage(String message); //{
    //System.out.println("Consumer received: " + message + "\n");
//    latch.countDown();
//  }

//  public CountDownLatch getLatch() {
//    return latch;
//  }

}