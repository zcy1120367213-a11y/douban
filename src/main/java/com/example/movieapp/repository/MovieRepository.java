package com.example.movieapp.repository;

import com.example.movieapp.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    boolean existsByTitle(String title);

    @Query("""
            select m from Movie m
            where lower(m.title) like lower(concat('%', :keyword, '%'))
               or lower(m.originalTitle) like lower(concat('%', :keyword, '%'))
            """)
    Page<Movie> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @EntityGraph(attributePaths = "reviews")
    @Query("select m from Movie m where m.id = :id")
    Optional<Movie> findDetailedById(@Param("id") Long id);
}
