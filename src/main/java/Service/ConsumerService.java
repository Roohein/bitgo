package Service;

import Model.Message;
import Model.User;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class ConsumerService {

    UserService userService = UserService.instance;
    EmailNotifier emailNotifier = new EmailNotifier();

    public void ConsumeMsg(Message msg){
        SendMessage(msg);
    }

    public void SendMessage(Message msg){
        ArrayList<User> lists = userService.getUsersListSubscribedToTopic(msg.coinName);
        for(User i:lists){
            emailNotifier.Notify(msg,i);
        }
    }
}
