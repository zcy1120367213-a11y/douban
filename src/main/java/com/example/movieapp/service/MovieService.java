package com.example.movieapp.service;

import com.example.movieapp.dto.MovieStats;
import com.example.movieapp.dto.MovieSummary;
import com.example.movieapp.dto.PageResponse;
import com.example.movieapp.form.CreateMovieForm;
import com.example.movieapp.form.ReviewForm;
import com.example.movieapp.model.Movie;
import com.example.movieapp.model.Review;
import com.example.movieapp.repository.MovieRepository;
import com.example.movieapp.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;

    public MovieService(MovieRepository movieRepository, ReviewRepository reviewRepository) {
        this.movieRepository = movieRepository;
        this.reviewRepository = reviewRepository;
    }

    @Transactional(readOnly = true)
    public PageResponse<MovieSummary> findMovies(int page, int size, String keyword) {
        Map<Long, MovieStats> statsMap = new HashMap<>();
        for (MovieStats stats : reviewRepository.summarizeByMovie()) {
            statsMap.put(stats.movieId(), stats);
        }

        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        Page<Movie> moviePage = normalizedKeyword.isEmpty()
                ? movieRepository.findAll(PageRequest.of(page, size))
                : movieRepository.searchByKeyword(normalizedKeyword, PageRequest.of(page, size));
        List<MovieSummary> content = moviePage.getContent()
                .stream()
                .map(movie -> {
                    MovieStats stats = statsMap.get(movie.getId());
                    return new MovieSummary(
                            movie.getId(),
                            movie.getTitle(),
                            movie.getOriginalTitle(),
                            movie.getGenre(),
                            movie.getReleaseYear(),
                            movie.getPosterUrl(),
                            movie.getSynopsis(),
                            stats == null ? 0.0 : stats.averageRating(),
                            stats == null ? 0L : stats.reviewCount()
                    );
                })
                .toList();

        return new PageResponse<>(
                content,
                moviePage.getNumber(),
                moviePage.getSize(),
                normalizedKeyword,
                moviePage.getTotalElements(),
                moviePage.getTotalPages(),
                moviePage.isFirst(),
                moviePage.isLast()
        );
    }

    @Transactional(readOnly = true)
    public Movie findMovieDetail(Long id) {
        return movieRepository.findDetailedById(id)
                .orElseThrow(() -> new IllegalArgumentException("电影不存在: " + id));
    }

    @Transactional(readOnly = true)
    public double calculateAverageRating(Movie movie) {
        return movie.getReviews()
                .stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }

    @Transactional
    public Review addReview(Long movieId, ReviewForm form) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new IllegalArgumentException("电影不存在: " + movieId));

        Review review = new Review();
        review.setMovie(movie);
        review.setNickname(form.getNickname().trim());
        review.setRating(form.getRating());
        review.setContent(form.getContent().trim());
        return reviewRepository.save(review);
    }

    @Transactional
    public Movie createMovie(CreateMovieForm form) {
        String normalizedTitle = form.getTitle().trim();
        if (movieRepository.existsByTitle(normalizedTitle)) {
            throw new IllegalStateException("电影已存在: " + normalizedTitle);
        }

        Movie movie = new Movie();
        movie.setTitle(normalizedTitle);
        movie.setOriginalTitle(form.getOriginalTitle().trim());
        movie.setDirector(form.getDirector().trim());
        movie.setCastMembers(form.getCastMembers().trim());
        movie.setGenre(form.getGenre().trim());
        movie.setReleaseYear(form.getReleaseYear());
        movie.setRegion(form.getRegion().trim());
        movie.setDurationMinutes(form.getDurationMinutes());
        movie.setSynopsis(form.getSynopsis().trim());
        movie.setPosterUrl(form.getPosterUrl().trim());
        return movieRepository.save(movie);
    }
}
