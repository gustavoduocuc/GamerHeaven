package com.duoc.GamerHeaven.service;

import com.duoc.GamerHeaven.exception.ResourceNotFoundException;
import com.duoc.GamerHeaven.model.VideoGame;
import com.duoc.GamerHeaven.repository.VideoGameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VideoGameServiceTest {

    @Mock
    private VideoGameRepository repo;

    @InjectMocks
    private VideoGameService service;

    @Test
    void listAllDelegatesToRepository() {
        when(repo.findAll()).thenReturn(List.of(new VideoGame("X", 10, "PC", true)));
        var res = service.listAll();
        assertEquals(1, res.size());
        verify(repo).findAll();
    }

    @Test
    void getByIdThrowsWhenMissing() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void createSavesEntity() {
        VideoGame v = new VideoGame("New", 20, "PS5", true);
        when(repo.save(any())).thenAnswer(i -> {
            VideoGame arg = i.getArgument(0);
            return arg;
        });
        var created = service.create(v);
        assertNotNull(created);
        verify(repo).save(v);
    }
}

