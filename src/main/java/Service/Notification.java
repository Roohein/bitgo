package Service;

import Model.Message;
import Model.User;

public interface Notification {
    public void Notify(Message msg, User user);
}
