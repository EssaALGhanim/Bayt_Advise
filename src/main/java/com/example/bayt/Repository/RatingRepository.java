package com.example.bayt.Repository;

import com.example.bayt.Model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating,Integer> {
    Rating findRatingById(Integer id);

}
