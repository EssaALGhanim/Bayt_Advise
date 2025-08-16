package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.Mosque;
import com.example.bayt.Service.MosqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/mosque")
public class MosqueController {

    private final MosqueService mosqueService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllMosques() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(mosqueService.getAllMosques());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMosque(@RequestBody @Valid Mosque mosque) {

        mosqueService.addMosque(mosque);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Mosque created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMosque(@PathVariable Integer id, @RequestBody @Valid Mosque mosque) {

        mosqueService.updateMosque(id, mosque);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Mosque updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMosque(@PathVariable Integer id) {
        mosqueService.deleteMosque(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Mosque deleted successfully"));
    }

    @PutMapping("/change-admin/{mosqueId}/{adminId}")
    public ResponseEntity<?> changeMosqueAdmin(@PathVariable Integer mosqueId, @PathVariable Integer adminId) {
        mosqueService.changeMosqueAdmin(mosqueId, adminId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Mosque admin changed successfully"));
    }

    @GetMapping("/get/sorted-by-tickets")
    public ResponseEntity<?> getSortedMosquesByNumberOfTickets() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(mosqueService.getSortedMosquesByNumberOfTickets());
    }
}