package repository;

import java.util.ArrayList;
import java.util.List;

import models.User;
import models.Mahasiswa;

public class UserRepository {
    private List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    public User findUserByName(String name) {
        for (User user : users) {
            if (user.getNama().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    public User findMahasiswaByNIM(String nim) {
        for (User user : users) {
            String userNim = user.getNim();
            if (userNim != null && userNim.equals(nim)) {
                return user;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}
