package com.duoc.GamerHeaven.controller;

import com.duoc.GamerHeaven.dto.VideoGameRequest;
import com.duoc.GamerHeaven.dto.VideoGameResponse;
import com.duoc.GamerHeaven.model.VideoGame;
import com.duoc.GamerHeaven.service.VideoGameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/videogames")
public class VideoGameController {

    private final VideoGameService service;

    public VideoGameController(VideoGameService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<VideoGameResponse>> list() {
        List<VideoGameResponse> resp = service.listAll().stream()
                .map(VideoGameResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoGameResponse> getById(@PathVariable Long id) {
        VideoGame v = service.getById(id);
        return ResponseEntity.ok(VideoGameResponse.fromEntity(v));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<List<VideoGameResponse>> findByTitle(@PathVariable String title) {
        List<VideoGameResponse> resp = service.findByTitle(title).stream()
                .map(VideoGameResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/platform/{platform}")
    public ResponseEntity<List<VideoGameResponse>> findByPlatform(@PathVariable String platform) {
        List<VideoGameResponse> resp = service.findByPlatform(platform).stream()
                .map(VideoGameResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @PostMapping
    public ResponseEntity<VideoGameResponse> create(@Valid @RequestBody VideoGameRequest request) {
        VideoGame v = new VideoGame(request.getTitle(), request.getPrice(), request.getPlatform(), request.isAvailable());
        VideoGame created = service.create(v);
        return ResponseEntity.created(URI.create("/api/videogames/" + created.getId()))
                .body(VideoGameResponse.fromEntity(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoGameResponse> update(@PathVariable Long id, @Valid @RequestBody VideoGameRequest request) {
        VideoGame updated = new VideoGame(request.getTitle(), request.getPrice(), request.getPlatform(), request.isAvailable());
        VideoGame result = service.update(id, updated);
        return ResponseEntity.ok(VideoGameResponse.fromEntity(result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

