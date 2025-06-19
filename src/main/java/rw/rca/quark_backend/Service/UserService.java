package rw.rca.quark_backend.Service;

import org.springframework.stereotype.Service;
import rw.rca.quark_backend.Entity.User;
import rw.rca.quark_backend.Exceptions.UserNotFound;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final ConcurrentHashMap<UUID,User> localStorage = new ConcurrentHashMap<>();
    public UserService(){}
    public User createUser(User user){
        if(localStorage.values().stream().anyMatch(u->u.getEmail().equals(user.getEmail()))){
            throw new RuntimeException("Email already exists");
        }
        User newUser = new User();
        newUser.setId(UUID.randomUUID());
        newUser.setEmail(user.getEmail());
        newUser.setName(user.getName());
        localStorage.put(newUser.getId(),newUser);
        return newUser ;
    }

    public User getUserById(UUID id) throws UserNotFound {
        User user= localStorage.get(id);
        if(user == null){
            throw  new UserNotFound();
        }
        return user;
    }
}
