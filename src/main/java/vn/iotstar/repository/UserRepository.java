package vn.iotstar.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.iotstar.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);
    Page<User> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Page<User> findByEmailContainingIgnoreCase(String email, Pageable pageable);
}
