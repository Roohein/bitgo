package Service;

import Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserService {
    // Due to time shortage did this (can be done using double locking mechanism)
    public static UserService instance = new UserService();
    public List<User> UsersList = new ArrayList<>();
    public void  addUser(User user){
        this.UsersList.add(user);
    }

    public ArrayList<User> getUsersListSubscribedToTopic(String topicName){
        ArrayList<User> lists= new ArrayList<>();
        for(User i:this.UsersList){
            System.out.println(i);
            if(i.subscription.contains(topicName)){
                lists.add(i);
            }
        }
        return lists;
    }


}
