package com.daulet.endterm.controller;

import com.daulet.endterm.entity.Artwork;
import com.daulet.endterm.service.ArtworkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artworks")
public class ArtworkController {

    private final ArtworkService artworkService;

    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @PostMapping
    public Artwork create(@RequestBody Artwork artwork) {
        return artworkService.create(artwork);
    }

    @GetMapping
    public List<Artwork> getAll() {
        return artworkService.getAll();
    }

    @GetMapping("/{id}")
    public Artwork getById(@PathVariable Long id) {
        return artworkService.getById(id);
    }

    @PutMapping("/{id}")
    public Artwork update(@PathVariable Long id, @RequestBody Artwork updated) {
        return artworkService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        artworkService.delete(id);
    }
}
