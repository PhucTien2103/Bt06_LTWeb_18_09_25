package vn.iotstar.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.Video;

import java.util.Optional;

public interface VideoService {
    Page<Video> search(String q, Pageable pageable);
    Optional<Video> findById(int id);
    Video save(Video v);
    void deleteById(int id);
}
