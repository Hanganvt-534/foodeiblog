package com.dailygroupcode.foodeiblog.service;

import com.dailygroupcode.foodeiblog.model.Categories;
import org.hibernate.Cache;

import java.util.List;

public interface ICategoryService {
    List<Categories> findAll();
    Categories findById(long id);
   Categories findByName(String name);
   void deleteById(Long id);
//   void createCategory(Categories category);
//   void updateCategory(Categories category);
 Categories save(Categories category);

}
