package service;

import Model.User;
import java.util.List;

public interface UserService { //Elle définit ce que le service doit faire, Pas comment il le fait
    void addUser(User user);
    User getUser(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
} 
