package com.example.movieapp.dto;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        String nickname,
        Integer rating,
        String content,
        LocalDateTime createdAt
) {
}
