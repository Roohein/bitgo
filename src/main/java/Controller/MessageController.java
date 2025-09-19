package Controller;


import Model.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;

public class MessageController {
    @Autowired
    public void receiveMessage(@RequestBody Message message){

    }
}
