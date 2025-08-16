package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.MaintenanceCondition;
import com.example.bayt.Service.MaintenanceConditionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/maintenance-condition")
public class MaintenanceConditionController {

    private final MaintenanceConditionService maintenanceConditionService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllMaintenanceConditions() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(maintenanceConditionService.getAllMaintenanceConditions());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMaintenanceCondition(@RequestBody @Valid MaintenanceCondition maintenanceCondition) {

        maintenanceConditionService.addMaintenanceCondition(maintenanceCondition);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("MaintenanceCondition created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMaintenanceCondition(@PathVariable Integer id, @RequestBody @Valid MaintenanceCondition maintenanceCondition) {

        maintenanceConditionService.updateMaintenanceCondition(id, maintenanceCondition);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceCondition updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMaintenanceCondition(@PathVariable Integer id) {
        maintenanceConditionService.deleteMaintenanceCondition(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceCondition deleted successfully"));
    }

    @GetMapping("/get/by-contract/{contractId}")
    public ResponseEntity<?> getAllMaintenanceConditionsForMaintenanceContract(@PathVariable Integer contractId) {
        return ResponseEntity.status(HttpStatus.OK.value()).body(maintenanceConditionService.getAllMaintenanceConditionsForMaintenanceContract(contractId));
    }
}