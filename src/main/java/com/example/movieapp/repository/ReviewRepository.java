package com.example.movieapp.repository;

import com.example.movieapp.dto.MovieStats;
import com.example.movieapp.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query("""
            select new com.example.movieapp.dto.MovieStats(
                r.movie.id,
                coalesce(avg(r.rating), 0),
                count(r)
            )
            from Review r
            group by r.movie.id
            """)
    List<MovieStats> summarizeByMovie();
}
