package com.daulet.endterm.service;

import com.daulet.endterm.entity.Artist;
import com.daulet.endterm.entity.Artwork;
import com.daulet.endterm.exception.ResourceNotFoundException;
import com.daulet.endterm.repository.ArtistRepository;
import com.daulet.endterm.repository.ArtworkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final ArtistRepository artistRepository;

    public ArtworkService(ArtworkRepository artworkRepository, ArtistRepository artistRepository) {
        this.artworkRepository = artworkRepository;
        this.artistRepository = artistRepository;
    }

    public Artwork create(Artwork artwork) {
        if (artwork.getTitle() == null || artwork.getTitle().isBlank()) {
            throw new IllegalArgumentException("Artwork title is required");
        }
        if (artwork.getYear() <= 0) {
            throw new IllegalArgumentException("Artwork year must be positive");
        }
        if (artwork.getPrice() < 0) {
            throw new IllegalArgumentException("Artwork price cannot be negative");
        }
        if (artwork.getArtist() == null || artwork.getArtist().getId() == null) {
            throw new IllegalArgumentException("Artwork must contain artist with id");
        }

        Long artistId = artwork.getArtist().getId();
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found: id=" + artistId));

        artwork.setArtist(artist);
        return artworkRepository.save(artwork);
    }

    public List<Artwork> getAll() {
        return artworkRepository.findAll();
    }

    public Artwork getById(Long id) {
        return artworkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found: id=" + id));
    }

    public Artwork update(Long id, Artwork updated) {
        Artwork existing = getById(id);

        if (updated.getTitle() != null && !updated.getTitle().isBlank()) {
            existing.setTitle(updated.getTitle());
        }
        if (updated.getYear() > 0) {
            existing.setYear(updated.getYear());
        }
        if (updated.getPrice() >= 0) {
            existing.setPrice(updated.getPrice());
        }

        if (updated.getArtist() != null && updated.getArtist().getId() != null) {
            Long artistId = updated.getArtist().getId();
            Artist artist = artistRepository.findById(artistId)
                    .orElseThrow(() -> new ResourceNotFoundException("Artist not found: id=" + artistId));
            existing.setArtist(artist);
        }

        return artworkRepository.save(existing);
    }

    public void delete(Long id) {
        Artwork existing = getById(id);
        artworkRepository.delete(existing);
    }
}
