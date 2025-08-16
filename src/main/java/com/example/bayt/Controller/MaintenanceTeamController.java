package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.MaintenanceTeam;
import com.example.bayt.Service.MaintenanceTeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/maintenance-team")
public class MaintenanceTeamController {

    private final MaintenanceTeamService maintenanceTeamService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllMaintenanceTeams() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(maintenanceTeamService.getAllMaintenanceTeams());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMaintenanceTeam(@RequestBody @Valid MaintenanceTeam maintenanceTeam) {

        maintenanceTeamService.addMaintenanceTeam(maintenanceTeam);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("MaintenanceTeam created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMaintenanceTeam(@PathVariable Integer id, @RequestBody @Valid MaintenanceTeam maintenanceTeam) {

        maintenanceTeamService.updateMaintenanceTeam(id, maintenanceTeam);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceTeam updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMaintenanceTeam(@PathVariable Integer id) {
        maintenanceTeamService.deleteMaintenanceTeam(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceTeam deleted successfully"));
    }

    @GetMapping("/get/costs/{teamId}")
    public ResponseEntity<?> getCostsForMaintenanceTeam(@PathVariable Integer teamId) {
        Double costs = maintenanceTeamService.getCostsForMaintenanceTeam(teamId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("MaintenanceTeam"+teamId+" Costs: "+ costs + " SAR"));
    }
    @GetMapping("/get/ai-advice/{contractId}")
    public ResponseEntity<?> getAiAdvice(@PathVariable Integer contractId){
        String advice = maintenanceTeamService.getAiAdvice(contractId);
        return ResponseEntity.status(HttpStatus.OK.value()).body(advice);
    }
}