package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.Rating;
import com.example.bayt.Service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rating")
public class RatingController {

    private final RatingService ratingService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllRatings() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(ratingService.getAllRatings());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRating(@RequestBody @Valid Rating rating) {

        ratingService.addRating(rating);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Rating created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRating(@PathVariable Integer id, @RequestBody @Valid Rating rating) {

        ratingService.updateRating(id, rating);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Rating updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRating(@PathVariable Integer id) {
        ratingService.deleteRating(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Rating deleted successfully"));
    }

    @GetMapping("/get/average/{teamId}")
    public ResponseEntity<?> getAverageRatingForMaintenanceTeam(@PathVariable Integer teamId) {
        double averageRating = ratingService.getAverageRatingForMaintenanceTeam(teamId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Average rating for maintenance team"+teamId+": " + averageRating) );
    }
}