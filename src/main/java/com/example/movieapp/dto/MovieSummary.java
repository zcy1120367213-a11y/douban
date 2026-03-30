package com.example.movieapp.dto;

public record MovieSummary(
        Long id,
        String title,
        String originalTitle,
        String genre,
        Integer releaseYear,
        String posterUrl,
        String synopsis,
        double averageRating,
        long reviewCount
) {
}
