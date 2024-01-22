package consumers;


import org.springframework.stereotype.Component;

@Component
public interface IConsumer {

  public void receiveMessage(String message); 
}