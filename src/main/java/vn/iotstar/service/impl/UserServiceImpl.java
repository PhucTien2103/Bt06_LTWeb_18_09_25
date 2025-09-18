package vn.iotstar.service.impl;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import vn.iotstar.entity.User;
import vn.iotstar.repository.UserRepository;
import vn.iotstar.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public Page<User> findAll(Pageable pageable) { return repo.findAll(pageable); }

    @Override
    public Optional<User> findById(int id) { return repo.findById(id); }

    @Override
    public User save(User u) { return repo.save(u); }

    @Override
    public void deleteById(int id) { repo.deleteById(id); }

    @Override
    public Page<User> search(String keyword, Pageable pageable) {
        if (!StringUtils.hasText(keyword)) return repo.findAll(pageable);
        // đơn giản: ưu tiên username → fullname → email
        Page<User> p = repo.findByUsernameContainingIgnoreCase(keyword, pageable);
        if (!p.isEmpty()) return p;
        p = repo.findByFullNameContainingIgnoreCase(keyword, pageable);
        if (!p.isEmpty()) return p;
        return repo.findByEmailContainingIgnoreCase(keyword, pageable);
    }
}
