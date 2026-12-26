package com.cafe.cafereview;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewRepository reviewRepository;

    public ReviewController(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @GetMapping
    public List<Review> getAllReviews() {
        return reviewRepository.findAllByOrderByReviewIdDesc();
    }

    @PostMapping
    public Review addReview(@RequestBody Review review) {

        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Rating must be between 1 and 5"
            );
        }

        return reviewRepository.save(review);
    }

    @DeleteMapping("/{id}")
    public String deleteReview(@PathVariable int id) {
        reviewRepository.deleteById(id);
        return "Review deleted successfully";
    }

    @PutMapping("/{id}")
    public Review updateReview(@PathVariable int id, @RequestBody Review updatedReview) {

        if (updatedReview.getRating() < 1 || updatedReview.getRating() > 5) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Rating must be between 1 and 5"
            );
        }

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setReviewerName(updatedReview.getReviewerName());
        review.setCafeName(updatedReview.getCafeName());
        review.setRating(updatedReview.getRating());
        review.setReviewTitle(updatedReview.getReviewTitle());
        review.setReviewText(updatedReview.getReviewText());

        return reviewRepository.save(review);
    }

    @GetMapping("/average/{cafeName}")
    public double getAverageRating(@PathVariable String cafeName) {

       List<Review> reviews = reviewRepository.findByCafeNameIgnoreCase(cafeName);

        if (reviews.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Review review : reviews) {
            total += review.getRating();
        }

        return total / reviews.size();
    }
}