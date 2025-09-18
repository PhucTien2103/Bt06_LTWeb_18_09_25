package vn.iotstar.service;

import java.util.*;
import org.springframework.data.domain.*;
import vn.iotstar.entity.User;

public interface UserService {
    Page<User> findAll(Pageable pageable);
    Optional<User> findById(int id);
    User save(User u);
    void deleteById(int id);
    Page<User> search(String keyword, Pageable pageable);
}
