package kh.edu.istad.b02m2restapi.repository;

import kh.edu.istad.b02m2restapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
}
