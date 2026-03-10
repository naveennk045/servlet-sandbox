package org.nk.service;

import org.nk.model.User;
import org.nk.repository.UserRepository;

import java.util.List;

public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public List<User> getUser(String email) throws Exception {
        return userRepository.getUser(email);
    }

}
