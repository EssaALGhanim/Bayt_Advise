package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.ZipCode;
import com.example.bayt.Service.ZipCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/zipcode")
public class ZipCodeController {

    private final ZipCodeService zipCodeService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllZipCodes() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(zipCodeService.getAllZipCodes());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addZipCode(@RequestBody @Valid ZipCode zipCode) {

        zipCodeService.addZipCode(zipCode);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("ZipCode created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateZipCode(@PathVariable Integer id, @RequestBody @Valid ZipCode zipCode) {
        zipCodeService.updateZipCode(id, zipCode);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("ZipCode updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteZipCode(@PathVariable Integer id) {
        zipCodeService.deleteZipCode(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("ZipCode deleted successfully"));
    }
}