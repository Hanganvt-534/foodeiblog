package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.model.About;
import com.dailygroupcode.foodeiblog.repository.AboutRepository;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AboutService {
    @Autowired
    AboutRepository aboutRepository;

    public static About getAboutInfo() {
        return null;
    }

//      public About getAboutInfo(){
//        return AboutRepository.findAll.stream().findFirst().orElse(null);
//      }
}
