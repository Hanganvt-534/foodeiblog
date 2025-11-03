package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.model.Categories;
import com.dailygroupcode.foodeiblog.repository.CategoryRepository;
import com.dailygroupcode.foodeiblog.service.ICategoryService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@Transactional
@AllArgsConstructor
@NoArgsConstructor
public class CategoryService implements ICategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public List<Categories> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Categories findById(long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @Override
    public Categories findByName(String name) {
        return categoryRepository.findByNameIgnoreCase(name.toLowerCase());
    }

    @Override
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }

    //   public void createCategory(Categories category) {
//
//   }
//    void updateCategory(Categories category);
    @Override
    public Categories save(Categories category) {
        return categoryRepository.save(category);
    }
}

