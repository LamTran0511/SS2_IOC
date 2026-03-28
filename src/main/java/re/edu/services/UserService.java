package re.edu.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.edu.models.User;
import re.edu.repositories.UserRepository;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public User findByID(String id) {
        return userRepository.findById(id);
    }

    public List<User> findByString(String keyword) {
        return userRepository.findByString(keyword);
    }
}
