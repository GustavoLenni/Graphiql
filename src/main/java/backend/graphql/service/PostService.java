package backend.graphql.service;

import backend.graphql.model.Post;
import backend.graphql.model.User;
import backend.graphql.repository.PostRepository;
import backend.graphql.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    @Autowired
    PostRepository postRepository;

    @Autowired
    UserRepository userRepository;

    public List<Post> getMyPosts(Long userId){
        findUser(userId);
        return postRepository.findByUserId(userId);
    }
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }
    public Post createPost(Long userId, String title){
        Post post = Post.builder()
                .title(title)
                .user(findUser(userId))
                .build();
        return postRepository.save(post);
    }

    private User findUser(Long userId){
        User user = userRepository.findById(userId).orElseThrow(
                ()-> new RuntimeException("User not Found"));
        return user;
    }
}
