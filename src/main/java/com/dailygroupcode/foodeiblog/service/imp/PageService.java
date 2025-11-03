package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.model.Pages;
import com.dailygroupcode.foodeiblog.repository.PagesRepository;
import com.dailygroupcode.foodeiblog.service.IPageService;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor

public class PageService implements IPageService {
    @Autowired
    PagesRepository pagesRepository;

    public List<Pages> findAll() {
        return pagesRepository.findAll();
    }

    public Pages getBySlug(String slug) {
        return pagesRepository.findBySlug(slug).orElse(null);
    }

//    @Override
//    public Page<PageRequest> findAll(Pageable pageable) {
//        Object PageMapper;
//        return pagesRepository.findAll(pageable).map(PageMapper::entityToResponse);
//    }
//    }
}



