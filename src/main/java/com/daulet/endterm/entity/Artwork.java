package com.daulet.endterm.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int year;
    private double price;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;

    public Artwork() {
    }

    public Artwork(String title, int year, double price, Artist artist) {
        this.title = title;
        this.year = year;
        this.price = price;
        this.artist = artist;
    }

    public Long getId() { return id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public int getYear() { return year; }

    public void setYear(int year) { this.year = year; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public Artist getArtist() { return artist; }

    public void setArtist(Artist artist) { this.artist = artist; }

    @Override
    public String toString() {
        return "Artwork{id=" + id + ", title='" + title + "', year=" + year + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artwork)) return false;
        Artwork artwork = (Artwork) o;
        return Objects.equals(id, artwork.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
