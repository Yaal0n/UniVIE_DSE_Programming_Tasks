package task8;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MessagingRabbitMQApplication {

  static final String topicExchangeName = "spring-boot-exchange";

  static final String queueName = "spring-boot";

  static final String hrMeetingQueueName = "hr-meeting-queue";
  static final String bookingMeetingQueueName = "booking-meeting-queue";
  static final String supervisorMeetingQueueName = "supervisor-meeting-queue";
  static final String shareholderMeetingQueueName = "shareholder-meeting-queue";
  static final String boardMeetingQueueName = "board-meeting-queue";
  
  @Bean
  Queue hrMeetingQueue() {
    return new Queue(hrMeetingQueueName, false);
  }

  @Bean
  Queue bookingMeetingQueue() {
    return new Queue(bookingMeetingQueueName, false);
  }
  
  @Bean
  Queue supervisorMeetingQueue() {
    return new Queue(supervisorMeetingQueueName, false);
  }

  @Bean
  Queue shareholderMeetingQueue() {
    return new Queue(shareholderMeetingQueueName, false);
  }
  
  @Bean
  Queue boardMeetingQueue() {
    return new Queue(boardMeetingQueueName, false);
  }

  @Bean
  TopicExchange exchange() {
    return new TopicExchange(topicExchangeName);
  }
  
  @Bean
  Binding hrMeetingBinding(@Qualifier("hrMeetingQueue") Queue hrMeetingQueue, TopicExchange exchange) {
    return BindingBuilder.bind(hrMeetingQueue).to(exchange).with("HRMeeting");
  }

  @Bean
  Binding bookingMeetingBinding(@Qualifier("bookingMeetingQueue") Queue bookingMeetingQueue, TopicExchange exchange) {
    return BindingBuilder.bind(bookingMeetingQueue).to(exchange).with("BookingMeeting");
  }
  
  @Bean
  Binding supervisorMeetingBinding(@Qualifier("supervisorMeetingQueue") Queue supervisorMeetingQueue, TopicExchange exchange) {
    return BindingBuilder.bind(supervisorMeetingQueue).to(exchange).with("SupervisorMeeting");
  }

  @Bean
  Binding shareholderMeetingBinding(@Qualifier("shareholderMeetingQueue") Queue shareholderMeetingQueue, TopicExchange exchange) {
    return BindingBuilder.bind(shareholderMeetingQueue).to(exchange).with("ShareholderMeeting");
  }
  
  @Bean
  Binding boardMeetingBinding(@Qualifier("boardMeetingQueue") Queue boardMeetingQueue, TopicExchange exchange) {
    return BindingBuilder.bind(boardMeetingQueue).to(exchange).with("BoardMeeting");
  }
  
  @Bean
  SimpleMessageListenerContainer hrMeetingContainer(ConnectionFactory connectionFactory,
                                                    HRMeetingConsumer hrMeetingConsumer) {
    return createContainer(connectionFactory, hrMeetingConsumer, hrMeetingQueueName);
  }

  @Bean
  SimpleMessageListenerContainer bookingMeetingContainer(ConnectionFactory connectionFactory,
                                                         BookingMeetingConsumer bookingMeetingConsumer) {
    return createContainer(connectionFactory, bookingMeetingConsumer, bookingMeetingQueueName);
  }
  
  @Bean
  SimpleMessageListenerContainer supervisorMeetingContainer(ConnectionFactory connectionFactory,
                                                    SupervisorMeetingConsumer supervisorMeetingConsumer) {
    return createContainer(connectionFactory, supervisorMeetingConsumer, supervisorMeetingQueueName);
  }

  @Bean
  SimpleMessageListenerContainer shareholderMeetingContainer(ConnectionFactory connectionFactory,
                                                         ShareholderMeetingConsumer shareholderMeetingConsumer) {
    return createContainer(connectionFactory, shareholderMeetingConsumer, shareholderMeetingQueueName);
  }
  
  @Bean
  SimpleMessageListenerContainer boardMeetingContainer(ConnectionFactory connectionFactory,
                                                    BoardMeetingConsumer boardMeetingConsumer) {
    return createContainer(connectionFactory, boardMeetingConsumer, boardMeetingQueueName);
  }


  private SimpleMessageListenerContainer createContainer(ConnectionFactory connectionFactory, 
                                                         Object consumer, 
                                                         String queueName) {
    MessageListenerAdapter adapter = new MessageListenerAdapter(consumer, "receiveMessage");
    SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
    container.setConnectionFactory(connectionFactory);
    container.setQueueNames(queueName);
    container.setMessageListener(adapter);
    return container;
  }

//  @Bean
//  SimpleMessageListenerContainer container(ConnectionFactory connectionFactory,
//      MessageListenerAdapter listenerAdapter) {
//    SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
//    container.setConnectionFactory(connectionFactory);
//    container.setQueueNames(queueName);
//    container.setMessageListener(listenerAdapter);
//    return container;
//  }

//  @Bean
//  MessageListenerAdapter listenerAdapter(IConsumer receiver) {
//    return new MessageListenerAdapter(receiver, "receiveMessage");
//  }

  public static void main(String[] args) throws InterruptedException {
//    while(true) {
    	SpringApplication.run(MessagingRabbitMQApplication.class, args);
//    }
    
  }

}