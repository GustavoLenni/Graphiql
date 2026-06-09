package backend.graphql.controller;

import backend.graphql.model.User;
import backend.graphql.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    UserService userService;

    @QueryMapping
    public User user(@Argument Long id){
        return userService.getMyUser(id);
    }
    @QueryMapping
    public List<User> users(){
        return userService.getAllUsers();
    }

    @MutationMapping
    public User createUser(@Argument String name){
        return userService.createUser(name);
    }


}