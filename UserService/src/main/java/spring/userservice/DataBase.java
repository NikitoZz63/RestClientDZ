package spring.userservice;

import java.util.ArrayList;
import java.util.List;

public class DataBase {

    public static List<User> users = new ArrayList<>();


    static {
        users.add(new User("Andr", 1, 1));
        users.add(new User("Ni", 2, 1));
        users.add(new User("33", 3, 2));
        users.add(new User("ds", 4, 2));
        users.add(new User("f", 5, 3));


    }

}
