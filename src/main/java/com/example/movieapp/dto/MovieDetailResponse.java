package com.example.movieapp.dto;

import java.util.List;

public record MovieDetailResponse(
        Long id,
        String title,
        String originalTitle,
        String director,
        String castMembers,
        String genre,
        Integer releaseYear,
        String region,
        Integer durationMinutes,
        String synopsis,
        String posterUrl,
        double averageRating,
        int reviewCount,
        List<ReviewResponse> reviews
) {
}
