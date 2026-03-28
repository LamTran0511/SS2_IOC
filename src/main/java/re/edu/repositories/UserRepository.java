package re.edu.repositories;

import org.springframework.stereotype.Repository;
import re.edu.models.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<User>();

    public UserRepository() {
        users.add(new User("01", "linh", "linh@gmail.com", "ADMIN"));
        users.add(new User("02", "nam", "nam@gmail.com", "USER"));
        users.add(new User("03", "an", "an@gmail.com", "MANAGER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(String id) {
        return users.stream().filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<User> findByString(String keyword) {
        return users.stream()
                .filter(u->u.getUsername() != null &&
                        u.getUsername().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
