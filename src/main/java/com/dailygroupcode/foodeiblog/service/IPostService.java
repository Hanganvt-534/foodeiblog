package com.dailygroupcode.foodeiblog.service;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.model.Posts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


public interface IPostService {
    //       @Override
//        public Page<Posts> findByTitleContainingIgnoreCase (String title, Pageable Pageable){
//            return postRepository.findByTitleContainingIgnoreCase(title,pageable)
//        }
//
//    }
//
    Page<Posts> findAll(Pageable pageable);

    Page<Posts> findAllByStatus(String status, Pageable pageable);

    List<Posts> getTop3MostViewedPost();

    Posts createPost(Posts post);
    Posts updatePost(Long id,Posts posts);
    void deletePost(Long id);

    Optional<Posts> findById(Long id);
    public ApiResponse<Objects> search(String name, String title, String create_at, String update_at, Pageable pageable);

}

