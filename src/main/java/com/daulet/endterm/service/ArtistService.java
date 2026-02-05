package com.daulet.endterm.service;

import com.daulet.endterm.entity.Artist;
import com.daulet.endterm.exception.ResourceNotFoundException;
import com.daulet.endterm.repository.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Artist create(Artist artist) {
        if (artist.getName() == null || artist.getName().isBlank()) {
            throw new IllegalArgumentException("Artist name is required");
        }
        if (artist.getCountry() == null || artist.getCountry().isBlank()) {
            throw new IllegalArgumentException("Artist country is required");
        }
        return artistRepository.save(artist);
    }

    public List<Artist> getAll() {
        return artistRepository.findAll();
    }

    public Artist getById(Long id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found: id=" + id));
    }

    public Artist update(Long id, Artist updated) {
        Artist existing = getById(id);

        if (updated.getName() != null && !updated.getName().isBlank()) {
            existing.setName(updated.getName());
        }
        if (updated.getCountry() != null && !updated.getCountry().isBlank()) {
            existing.setCountry(updated.getCountry());
        }

        return artistRepository.save(existing);
    }

    public void delete(Long id) {
        Artist existing = getById(id);
        artistRepository.delete(existing);
    }
}
