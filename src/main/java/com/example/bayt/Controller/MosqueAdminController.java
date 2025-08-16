package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.MosqueAdmin;
import com.example.bayt.Service.MosqueAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/mosque-admin")
public class MosqueAdminController {

    private final MosqueAdminService mosqueAdminService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllMosqueAdmins() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(mosqueAdminService.getAllMosqueAdmins());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMosqueAdmin(@RequestBody @Valid MosqueAdmin mosqueAdmin) {

        mosqueAdminService.addMosqueAdmin(mosqueAdmin);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("MosqueAdmin created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMosqueAdmin(@PathVariable Integer id, @RequestBody @Valid MosqueAdmin mosqueAdmin) {

        mosqueAdminService.updateMosqueAdmin(id, mosqueAdmin);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MosqueAdmin updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMosqueAdmin(@PathVariable Integer id) {
        mosqueAdminService.deleteMosqueAdmin(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MosqueAdmin deleted successfully"));
    }
}