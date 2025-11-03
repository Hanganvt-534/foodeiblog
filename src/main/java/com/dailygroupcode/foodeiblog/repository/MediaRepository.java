package com.dailygroupcode.foodeiblog.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface MediaRepository {

    void deletePost(String id, String page);
}
