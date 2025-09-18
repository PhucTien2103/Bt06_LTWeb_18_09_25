package vn.iotstar.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // Tìm theo tên (list)
    List<Category> findByCategoryNameContaining(String name);

    // Tìm theo tên (phân trang)
    Page<Category> findByCategoryNameContaining(String name, Pageable pageable);
}
