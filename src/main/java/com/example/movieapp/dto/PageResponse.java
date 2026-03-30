package com.example.movieapp.dto;

import java.util.List;

public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        String keyword,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last
) {
}
