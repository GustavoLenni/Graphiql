package backend.graphql.controller;

import backend.graphql.model.Post;
import backend.graphql.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class PostController {
    @Autowired
    PostService postService;

    @QueryMapping
    public List<Post> post(@Argument Long userId){
       return postService.getMyPosts(userId);
    }
    @QueryMapping
    public List<Post> posts(){
        return postService.getAllPosts();
    }

    @MutationMapping
    public Post createPost(@Argument Long userId, @Argument String title){
       return postService.createPost(userId,title);
    }

}
