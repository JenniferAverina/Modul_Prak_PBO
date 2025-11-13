package controller;

import repository.MahasiswaRepository;

public class UserController {
    private UserRepository userRepository;

    public UserController() {
        this.userRepository = new UserRepository();
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    
}
