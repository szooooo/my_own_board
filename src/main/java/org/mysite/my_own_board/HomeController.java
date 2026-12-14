package org.mysite.my_own_board;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class HomeController {

    private final PostRepository postRepository;

    public HomeController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/list")
    public List<Post> list() {
        List<Post> posts = postRepository.findAll();
        return posts;
    }


//    @PostMapping("/create")
//    public ResponseEntity<Post> create(@RequestBody Post post,
//                                 HttpSession session) {
//        if(session.getAttribute("loginUser") == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//        }
//        postRepository.save(post);
//        return ResponseEntity.ok(post);
//    }

    @PostMapping("/create")
    public ResponseEntity<Post> create(@RequestBody Post post,
                                       HttpServletRequest request) {
        if(request.getAttribute("loginUser") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        postRepository.save(post);
        return ResponseEntity.ok(post);
    }

    @GetMapping("/detail/{id}")
    public Post detail(@PathVariable Long id) {
        Post post = postRepository.findById(id).orElseThrow();
        return post;
    }

    @PutMapping("/update/{id}")
    public Post update(@PathVariable Long id,
                       @RequestBody Post modified_post) {
        Post post = postRepository.findById(id).orElseThrow();

        post.setTitle(modified_post.getTitle());
        post.setContent(modified_post.getContent());
        postRepository.save(post);

        return post;
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
