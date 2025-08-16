package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.Charity;
import com.example.bayt.Service.CharityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/charity")
public class CharityController {

    private final CharityService charityService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllCharities() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(charityService.getAllCharities());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCharity(@RequestBody @Valid Charity charity) {

        charityService.addCharity(charity);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Charity created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCharity(@PathVariable Integer id, @RequestBody @Valid Charity charity) {
        charityService.updateCharity(id, charity);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Charity updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCharity(@PathVariable Integer id) {
        charityService.deleteCharity(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Charity deleted successfully"));
    }

    @GetMapping("/get/total-costs/{id}")
    public ResponseEntity<?> getAllCharityCosts(@PathVariable Integer id) {
        Double totalCosts = charityService.getAllCharityCosts(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(totalCosts);
    }

    @GetMapping("/get/by-zipcode/{zipcode}")
    public ResponseEntity<?> getCharityThatCoversZipcode(@PathVariable String zipcode) {
        return ResponseEntity.status(HttpStatus.OK.value()).body(charityService.getCharityThatCoversZipcode(zipcode));
    }

    @PostMapping("/start-contract/{ticketId}/{charityId}")
    public ResponseEntity<?> startContract(@PathVariable Integer ticketId,@PathVariable Integer charityId) {
        charityService.startContract(ticketId,charityId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Contract started successfully"));
    }

    @PutMapping("/change-maintenance-team/{contractId}/{teamId}")
    public ResponseEntity<?> changeMaintenanceTeam(@PathVariable Integer contractId, @PathVariable Integer teamId) {
        charityService.changeMaintenanceTeam(contractId, teamId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Maintenance team changed successfully"));
    }

    @PutMapping("/delay-contract/{contractId}/{days}")
    public ResponseEntity<?> delayContract(@PathVariable Integer contractId, @PathVariable Integer days) {
        charityService.delayContract(contractId, days);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Contract delayed successfully"));
    }

    @GetMapping("/get/avg-response-time/{charityId}")
    public ResponseEntity<?> getCharityAvgResponseTimeInHours(@PathVariable Integer charityId) {
        Double avgResponseTime = charityService.CharityAvgResponseTimeInHours(charityId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Avg response time in hours: " + avgResponseTime));
    }
}