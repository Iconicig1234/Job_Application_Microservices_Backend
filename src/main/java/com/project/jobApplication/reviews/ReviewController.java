package com.project.jobApplication.reviews;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies/{companyId}/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public ResponseEntity<List<Review>> findByCompanyId(@PathVariable Long companyId){
        return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> addReview(@PathVariable Long companyId, @RequestBody Review review){
        boolean reviewAdded = reviewService.addReview(companyId, review);
        if(reviewAdded) return ResponseEntity.ok("Review added successfully !!");
        else return new ResponseEntity<>("Oops! Review Not Added", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{reviewId}")
    public ResponseEntity<Review> getReview(@PathVariable Long companyId, @PathVariable Long reviewId){
        Review review =  reviewService.getReview(companyId, reviewId);
        if(review != null)  return new ResponseEntity<>(review, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long companyId,
                                               @PathVariable Long reviewId, @RequestBody Review updatedReview){
        boolean updated = reviewService.updateReview(companyId, reviewId, updatedReview);
         if(updated) return new ResponseEntity<>("Review updated successfully!!", HttpStatus.OK);
         else return new ResponseEntity<>("Error Updating Review!", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long companyId, @PathVariable Long reviewId){
        boolean deleted = reviewService.deleteReview(companyId, reviewId);
        if(deleted) return new ResponseEntity<>("Deleted successfully!!", HttpStatus.OK);
        else return new ResponseEntity<>("Error Deleting Review!", HttpStatus.NOT_FOUND);
    }
}
