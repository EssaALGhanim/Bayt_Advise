package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.Picture;
import com.example.bayt.Service.PictureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/picture")
public class PictureController {

    private final PictureService pictureService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllPictures() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(pictureService.getAllPictures());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPicture(@RequestBody @Valid Picture picture) {

        pictureService.addPicture(picture);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Picture created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePicture(@PathVariable Integer id, @RequestBody @Valid Picture picture) {

        pictureService.updatePicture(id, picture);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Picture updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePicture(@PathVariable Integer id) {
        pictureService.deletePicture(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Picture deleted successfully"));
    }
}