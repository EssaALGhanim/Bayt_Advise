package com.example.bayt.Repository;

import com.example.bayt.Model.MaintenanceTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceTeamRepository extends JpaRepository<MaintenanceTeam,Integer> {
    MaintenanceTeam findMaintenanceTeamById(Integer id);

    List<MaintenanceTeam> findAllByCharityId(Integer charityId);

    MaintenanceTeam findBySpecialization(String specialization);

    MaintenanceTeam findBySpecializationAndCharityId(String specialization, Integer charityId);
}
