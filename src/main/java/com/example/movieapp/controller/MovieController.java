package com.example.movieapp.controller;

import com.example.movieapp.dto.MovieDetailResponse;
import com.example.movieapp.dto.PageResponse;
import com.example.movieapp.dto.MovieSummary;
import com.example.movieapp.dto.ReviewResponse;
import com.example.movieapp.form.CreateMovieForm;
import com.example.movieapp.form.ReviewForm;
import com.example.movieapp.model.Movie;
import com.example.movieapp.model.Review;
import com.example.movieapp.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovieDetailResponse createMovie(@Valid @RequestBody CreateMovieForm createMovieForm) {
        Movie movie = movieService.createMovie(createMovieForm);
        return toMovieDetailResponse(movie);
    }

    @GetMapping
    public PageResponse<MovieSummary> listMovies(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size
    ) {
        return movieService.findMovies(page, size, keyword);
    }

    @GetMapping("/{id}")
    public MovieDetailResponse getMovie(@PathVariable Long id) {
        Movie movie = movieService.findMovieDetail(id);
        return toMovieDetailResponse(movie);
    }

    private MovieDetailResponse toMovieDetailResponse(Movie movie) {
        List<ReviewResponse> reviews = movie.getReviews()
                .stream()
                .map(this::toReviewResponse)
                .toList();

        return new MovieDetailResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getOriginalTitle(),
                movie.getDirector(),
                movie.getCastMembers(),
                movie.getGenre(),
                movie.getReleaseYear(),
                movie.getRegion(),
                movie.getDurationMinutes(),
                movie.getSynopsis(),
                movie.getPosterUrl(),
                movieService.calculateAverageRating(movie),
                reviews.size(),
                reviews
        );
    }

    @PostMapping("/{id}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse addReview(@PathVariable Long id, @Valid @RequestBody ReviewForm reviewForm) {
        Review review = movieService.addReview(id, reviewForm);
        return toReviewResponse(review);
    }

    private ReviewResponse toReviewResponse(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getNickname(),
                review.getRating(),
                review.getContent(),
                review.getCreatedAt()
        );
    }
}
