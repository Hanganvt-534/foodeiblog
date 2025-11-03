package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.model.Posts;
import com.dailygroupcode.foodeiblog.repository.PagesRepository;
import com.dailygroupcode.foodeiblog.repository.PostRepository;
import com.dailygroupcode.foodeiblog.service.imp.PostService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/post")

public class PostController {

    PostService postService;


    //    @GetMapping
//    public List<Posts> findAll(){
//        return postService.findAll();
//    }

    @GetMapping
    public ApiResponse<Object> getAll(@RequestParam(defaultValue = "1") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<Posts> post = postService.findAll(pageable);
        return ApiResponse.builder()
                .code(200)
                .result(post)
                .build();
    }

    @GetMapping("api/post/search")
    public ApiResponse<Object> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String create_at,
            @RequestParam(required = false) String update_at,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "100") int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id"));
        ApiResponse<?> response = postService.search(name, title, create_at, update_at, pageable);
        return ApiResponse.builder()
                .code(200)
                .result(response)
                .build();

    }


    @PostMapping("/create")
    public ResponseEntity<Posts> createPost(@RequestBody Posts post) {
        Posts createdPost = postService.createPost(post);
        return ResponseEntity.ok(createdPost);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
//    @PutMapping("/update/{id}")
//    public ResponseEntity<Posts> updatePost(@PathVariable Long id, @Valid @ModelAttribute Posts post, @RequestParam(value = "file", required = false )MultipartFile file) throws IOException{
//        Optional<Posts> optionalPost = postService.findById(id);
//        if(optionalPost.isPresent()){
//            Posts existingPost = optionalPost.get();
//            existingPost.setTitle(post.getTitle());
//            existingPost.setContent(post.getContent());
//
//            if(file != null && !file.isEmpty()){
//
//            }
//        }
//    }


    @GetMapping("/top3-most-viewed")
    public ResponseEntity<List<Posts>> getTop3MostViewedPost() {
        List<Posts> top3MostViewed = postService.getTop3MostViewedPost();
        return new ResponseEntity<>(top3MostViewed, HttpStatus.OK);
    }


}
