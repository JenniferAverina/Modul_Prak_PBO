package modull4.controller;

import java.util.ArrayList;

import modull4.models.User;
import modull4.repository.UserRepository;

public class UserController {
    UserRepository userRepository;

    public UserController() {
        this.userRepository = new UserRepository();
    }

    public ArrayList<User> printMenuByUserData(String nama) {
        return userRepository.findUserByname(nama);
    }
    
}
