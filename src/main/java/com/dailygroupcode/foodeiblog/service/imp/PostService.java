package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.model.Posts;
import com.dailygroupcode.foodeiblog.repository.PostRepository;
import com.dailygroupcode.foodeiblog.service.IPostService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class PostService implements IPostService {
    @Autowired
    PostRepository postRepository;

    public static List<Posts> getAllPages() {
        return null;
    }


//    @Override
//        public Page<Posts> findAllByStatus(String status, Pageable pageable){
//            return postRepository.findAllByStatus(status, pageable);
//        }

    /// /        @Override
    /// /        public Posts save (Posts post){
    /// /            return postRepository.save(post);
    /// /        }
//       @Override
//        public Page<Posts> findByTitleContainingIgnoreCase (String title, Pageable Pageable){
//            return postRepository.findByTitleContainingIgnoreCase(title,pageable)
//        }
//
//    }
//
    @Override
    public Page<Posts> findAll(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    @Override
    public Page<Posts> findAllByStatus(String status, Pageable pageable) {
        return null;
    }

    @Override
    public List<Posts> getTop3MostViewedPost() {
        return List.of();
    }

    @Override
    public Posts createPost(Posts post) {
        return null;
    }

    @Override
    public Posts updatePost(Long id, Posts posts) {
        return null;
    }

    @Override
    public void deletePost(Long id) {

    }

    @Override
    public Optional<Posts> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public ApiResponse<Objects> search(String name, String title, String create_at, String update_at, Pageable pageable) {
        Page<Posts> post = postRepository.search(name, title, create_at, update_at,pageable);
        if(!post.isEmpty()){
            return ApiResponse.<Objects> builder()
                    .code(200)
                    .message("tim bai viet thanh cong")
                    .build();
        }
        return null;
    }
}
//
//    @Override
//    public ApiResponse<Objects> search(String name, String title, String create_at, String update_at, Pageable pageable) {
//        Page<Posts> post = postRepository.search(name, title, create_at, update_at, pageable);
//        if (post.isEmpty()) {
//            return null;
//        }
//       return
//    }
//}



