package com.shadrack.taskmanager.repository;

import com.shadrack.taskmanager.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long>  {

       boolean existsByName(String name);

        Optional<Category> findByName(String name);

        //Find all subcategories of a parent category
        List<Category> findByParentCategoryId(Long parentCategoryId);
}
