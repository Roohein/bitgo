package Model;

import java.util.HashSet;

public class User {
    public static int counter=0;
    public int id;
    public String name;
    public String email;
    public String phone;
    public HashSet<String> subscription;

    public User(String name,String email,String phone) {
        this.id=++counter;
        this.name = name;
        this.subscription = new HashSet<>();
        this.email=email;
        this.phone=phone;
    }

    public void subscribe(String name){
        this.subscription.add(name);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", subscription=" + subscription +
                '}';
    }
}
