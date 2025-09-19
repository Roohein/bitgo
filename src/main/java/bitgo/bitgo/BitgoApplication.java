package bitgo.bitgo;

import Model.Message;
import Model.User;
import Service.ConsumerService;
import Service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BitgoApplication {

	public static void main(String[] args) {
		SpringApplication.run(BitgoApplication.class, args);
		User user1= new User("roohein","roohein@gmail.com","9876464302");
		User user2= new User("roohein12","roohein1@gmail.com","9876464303");
		UserService userService = UserService.instance;
		userService.addUser(user1);
		userService.addUser(user2);
		user1.subscribe("bit");
		user1.subscribe("apple");
		user2.subscribe("apple");
		ConsumerService consume= new ConsumerService();
		Message msg1= new Message("bit",99.0,123L,102.3,122.3);
		Message msg2= new Message("apple",99.0,123L,102.3,122.3);
		Message msg3= new Message("coin",99.0,123L,102.3,122.3);
		consume.ConsumeMsg(msg1);
		consume.ConsumeMsg(msg2);

	}

}
