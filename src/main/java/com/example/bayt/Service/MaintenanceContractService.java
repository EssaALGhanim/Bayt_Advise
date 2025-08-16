package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.MaintenanceContract;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Model.MaintenanceTeam;
import com.example.bayt.Repository.MaintenanceContractRepository;
import com.example.bayt.Repository.TicketRepository;
import com.example.bayt.Repository.MaintenanceTeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceContractService {

    private final MaintenanceContractRepository maintenanceContractRepository;
    private final TicketRepository ticketRepository;
    private final MaintenanceTeamRepository maintenanceTeamRepository;

    public List<MaintenanceContract> getAllMaintenanceContracts() {
        return maintenanceContractRepository.findAll();
    }

    public void addMaintenanceContract(MaintenanceContract maintenanceContract) {

        Ticket ticket = ticketRepository.findTicketById(maintenanceContract.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(maintenanceContract.getMaintenanceTeamId());
        if (maintenanceTeam == null) {
            throw new ApiException("MaintenanceTeam not found");
        }
        maintenanceContractRepository.save(maintenanceContract);
    }

    public void updateMaintenanceContract(Integer id, MaintenanceContract maintenanceContract) {
        MaintenanceContract oldMaintenanceContract = maintenanceContractRepository.findMaintenanceContractById(id);
        if (oldMaintenanceContract == null) {
            throw new ApiException("MaintenanceContract not found");
        }

        Ticket ticket = ticketRepository.findTicketById(maintenanceContract.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }

        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(maintenanceContract.getMaintenanceTeamId());
        if (maintenanceTeam == null) {
            throw new ApiException("MaintenanceTeam not found");
        }

        oldMaintenanceContract.setStart_date(maintenanceContract.getStart_date());
        oldMaintenanceContract.setEnd_date(maintenanceContract.getEnd_date());
        oldMaintenanceContract.setCosts(maintenanceContract.getCosts());
        oldMaintenanceContract.setTicketId(maintenanceContract.getTicketId());
        oldMaintenanceContract.setMaintenanceTeamId(maintenanceContract.getMaintenanceTeamId());
        maintenanceContractRepository.save(oldMaintenanceContract);
    }

    public void deleteMaintenanceContract(Integer id) {
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(id);
        if (maintenanceContract == null) {
            throw new ApiException("MaintenanceContract not found");
        }
        maintenanceContractRepository.delete(maintenanceContract);
    }

    public void addCosts(Double cost, Integer id) {
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(id);
        if (maintenanceContract == null) {
            throw new ApiException("MaintenanceContract not found");
        }
        maintenanceContract.setCosts(maintenanceContract.getCosts() + cost);
        maintenanceContractRepository.save(maintenanceContract);
    }

    public List<MaintenanceContract> getContractsNearDeadLine(Integer daysBeforeDeadLine) {
        List<MaintenanceContract> contracts = maintenanceContractRepository.findAll();
        if (contracts == null){
            throw new ApiException("MaintenanceContract not found");
        }

        List<MaintenanceContract> inProgressContracts = new ArrayList<>();
        for (MaintenanceContract contract : contracts) {
            Ticket ticket = ticketRepository.findTicketById(contract.getTicketId());
             if (ticket == null){
                 continue;
             }
             if (ticket.getStatus().equalsIgnoreCase("in_progress")){
                 inProgressContracts.add(contract);
             }
        }
        if (inProgressContracts.isEmpty()){
            throw new ApiException("In progress maintenanceContract not found");
        }

        List<MaintenanceContract> deadLineContracts = new ArrayList<>();
        for (MaintenanceContract contract : inProgressContracts) {
            if (contract.getEnd_date().toLocalDate().isBefore(LocalDate.now().plusDays(daysBeforeDeadLine))){
                deadLineContracts.add(contract);
            }
        }
        if (deadLineContracts.isEmpty()){
            throw new ApiException("No contracts were found with dead lined in that time range");
        }
        return deadLineContracts;
    }

}