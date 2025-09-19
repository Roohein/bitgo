package Service;

import Model.Message;
import Model.User;
import org.springframework.stereotype.Service;

@Service
public class EmailNotifier implements Notification {
    @Override
    public void Notify(Message msg, User user) {
        System.out.println("sent "+ user.email+"  "+msg);
    }
}
