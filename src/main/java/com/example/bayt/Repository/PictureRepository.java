package com.example.bayt.Repository;

import com.example.bayt.Model.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PictureRepository extends JpaRepository<Picture,Integer> {
    Picture findPictureById(Integer id);
}
