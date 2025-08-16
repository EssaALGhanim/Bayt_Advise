package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.MaintenanceCondition;
import com.example.bayt.Model.MaintenanceContract;
import com.example.bayt.Model.MaintenanceTeam;
import com.example.bayt.Repository.MaintenanceConditionRepository;
import com.example.bayt.Repository.MaintenanceContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceConditionService {

    private final MaintenanceConditionRepository maintenanceConditionRepository;
    private final MaintenanceContractRepository maintenanceContractRepository;

    public List<MaintenanceCondition> getAllMaintenanceConditions() {
        return maintenanceConditionRepository.findAll();
    }

    public void addMaintenanceCondition(MaintenanceCondition maintenanceCondition) {
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(maintenanceCondition.getMaintenanceContractId());
        if (maintenanceContract == null) {
            throw new ApiException("MaintenanceContract not found");
        }
        maintenanceConditionRepository.save(maintenanceCondition);
    }

    public void updateMaintenanceCondition(Integer id, MaintenanceCondition maintenanceCondition) {
        MaintenanceCondition oldMaintenanceCondition = maintenanceConditionRepository.findMaintenanceConditionById(id);
        if (oldMaintenanceCondition == null) {
            throw new ApiException("MaintenanceCondition not found");
        }

        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(maintenanceCondition.getMaintenanceContractId());
        if (maintenanceContract == null) {
            throw new ApiException("MaintenanceContract not found");
        }

        oldMaintenanceCondition.setTitle(maintenanceCondition.getTitle());
        oldMaintenanceCondition.setDiscerption(maintenanceCondition.getDiscerption());
        oldMaintenanceCondition.setMaintenanceContractId(maintenanceCondition.getMaintenanceContractId());
        maintenanceConditionRepository.save(oldMaintenanceCondition);
    }

    public void deleteMaintenanceCondition(Integer id) {
        MaintenanceCondition maintenanceCondition = maintenanceConditionRepository.findMaintenanceConditionById(id);
        if (maintenanceCondition == null) {
            throw new ApiException("MaintenanceCondition not found");
        }
        maintenanceConditionRepository.delete(maintenanceCondition);
    }

    public List<MaintenanceCondition> getAllMaintenanceConditionsForMaintenanceContract(Integer contractId) {
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(contractId);
        if (maintenanceContract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        List<MaintenanceCondition> conditions = maintenanceConditionRepository.findAllByMaintenanceContractId(contractId);
        if (conditions == null){
            throw new ApiException("MaintenanceCondition not found");
        }
        return conditions;
    }
}
