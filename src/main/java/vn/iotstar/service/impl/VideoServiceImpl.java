package vn.iotstar.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.Video;
import vn.iotstar.repository.VideoRepository;
import vn.iotstar.service.VideoService;

import java.util.Optional;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository repo;

    @Override
    public Page<Video> search(String q, Pageable pageable) {
        if (q == null || q.isBlank()) return repo.findAll(pageable);
        return repo.findByTitleContainingIgnoreCase(q, pageable);
    }

    @Override
    public Optional<Video> findById(int id) { return repo.findById(id); }

    @Override
    public Video save(Video v) { return repo.save(v); }

    @Override
    public void deleteById(int id) { repo.deleteById(id); }
}
