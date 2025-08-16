package com.example.bayt.Repository;

import com.example.bayt.Model.MaintenanceContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceContractRepository extends JpaRepository<MaintenanceContract,Integer> {
    MaintenanceContract findMaintenanceContractById(Integer id);


    List<MaintenanceContract> findAllByMaintenanceTeamId(Integer maintenanceTeamId);


}
