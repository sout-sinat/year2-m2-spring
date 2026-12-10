package kh.edu.istad.b02m2restapi.repository;

import kh.edu.istad.b02m2restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
    @Query(" SELECT c FROM Category c WHERE LOWER(c.name) LIKE %?#{[0].toLowerCase()}%")
    List<Category> filterCategories(String name, Sort sort);
}

