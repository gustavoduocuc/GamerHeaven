package com.duoc.GamerHeaven.repository;

import com.duoc.GamerHeaven.model.VideoGame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoGameRepository extends JpaRepository<VideoGame, Long> {
    List<VideoGame> findByTitleContainingIgnoreCase(String title);
    List<VideoGame> findByPlatformIgnoreCase(String platform);
}

