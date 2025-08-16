package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.MaintenanceContract;
import com.example.bayt.Service.MaintenanceContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/maintenance-contract")
public class MaintenanceContractController {

    private final MaintenanceContractService maintenanceContractService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllMaintenanceContracts() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(maintenanceContractService.getAllMaintenanceContracts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMaintenanceContract(@RequestBody @Valid MaintenanceContract maintenanceContract) {

        maintenanceContractService.addMaintenanceContract(maintenanceContract);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("MaintenanceContract created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMaintenanceContract(@PathVariable Integer id, @RequestBody @Valid MaintenanceContract maintenanceContract) {

        maintenanceContractService.updateMaintenanceContract(id, maintenanceContract);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceContract updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMaintenanceContract(@PathVariable Integer id) {
        maintenanceContractService.deleteMaintenanceContract(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceContract deleted successfully"));
    }

    @PutMapping("/add-costs/{id}/{cost}")
    public ResponseEntity<?> addCosts(@PathVariable Integer id, @PathVariable Double cost) {
        maintenanceContractService.addCosts(cost, id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Costs added successfully"));
    }

    @GetMapping("/get/near-deadline/{days}")
    public ResponseEntity<?> getContractsNearDeadLine(@PathVariable Integer days) {
        return ResponseEntity.status(HttpStatus.OK.value()).body(maintenanceContractService.getContractsNearDeadLine(days));
    }
}