package com.example.bayt.Repository;

import com.example.bayt.Model.MaintenanceCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceConditionRepository extends JpaRepository<MaintenanceCondition,Integer> {
    MaintenanceCondition findMaintenanceConditionById(Integer id);

    List<MaintenanceCondition> findAllByMaintenanceContractId(Integer maintenanceContractId);
}
