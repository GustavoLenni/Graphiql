package backend.graphql.service;

import backend.graphql.model.User;
import backend.graphql.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public User getMyUser(Long id){
        return userRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("User not found"));
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    public User createUser(String name){
        return userRepository.save(addUser(name));
    }

    private User addUser(String name){
        User user = User.builder()
                .name(name)
                .build();
        return user;
    }


}
