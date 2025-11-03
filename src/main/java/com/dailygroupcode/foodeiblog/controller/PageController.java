package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.model.Pages;
import com.dailygroupcode.foodeiblog.model.Posts;
import com.dailygroupcode.foodeiblog.repository.PagesRepository;
import com.dailygroupcode.foodeiblog.service.imp.PageService;
import com.dailygroupcode.foodeiblog.service.imp.PostService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/user")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@RestController

public class PageController {
    @Autowired
    PageService pageService;
    @Autowired
    PagesRepository pagesRepository;
//    @GetMapping
//    public ApiResponse<?> getAll(@RequestParam(defaultValue = "1") int page,
//                                 @RequestParam(defaultValue = "100") int size){
//        Pageable pageable = PageRequest.of(page -1, size);
//        Page<PageRequest> pages = pagesRepository.findAll(pageable);
//        return  ApiResponse.builder()
//                .code(200)
//                .message(" ok da getll")
//                .build()
//    }
    @GetMapping
    public ApiResponse<Object> getAllPages(){
        List<Posts> post = PostService.getAllPages();
        return ApiResponse.builder().result(post).build();

    }
    @GetMapping("/{slug}")
    public Pages getBySlug(@PathVariable String slug){
        return pageService.getBySlug(slug);
    }
//    @GetMapping("/{list}")
//    public ApiResponse<Object> getPageByList(@PathVariable String list){
//        return PageService.getByList(list)
//    }

}
