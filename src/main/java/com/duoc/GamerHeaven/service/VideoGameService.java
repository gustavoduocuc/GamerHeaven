package com.duoc.GamerHeaven.service;

import com.duoc.GamerHeaven.exception.ResourceNotFoundException;
import com.duoc.GamerHeaven.model.VideoGame;
import com.duoc.GamerHeaven.repository.VideoGameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VideoGameService {

    private final VideoGameRepository repository;

    public VideoGameService(VideoGameRepository repository) {
        this.repository = repository;
    }

    public List<VideoGame> listAll() {
        return repository.findAll();
    }

    public VideoGame getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("VideoGame", id));
    }

    public List<VideoGame> findByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    public List<VideoGame> findByPlatform(String platform) {
        return repository.findByPlatformIgnoreCase(platform);
    }

    @Transactional
    public VideoGame create(VideoGame v) {
        return repository.save(v);
    }

    @Transactional
    public VideoGame update(Long id, VideoGame updated) {
        VideoGame existing = getById(id);
        existing.updateFrom(updated);
        return repository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("VideoGame", id);
        }
        repository.deleteById(id);
    }
}

