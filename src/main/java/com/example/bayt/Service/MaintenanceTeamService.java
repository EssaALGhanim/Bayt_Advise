package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.MaintenanceContract;
import com.example.bayt.Model.MaintenanceTeam;
import com.example.bayt.Model.Charity;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Repository.MaintenanceContractRepository;
import com.example.bayt.Repository.MaintenanceTeamRepository;
import com.example.bayt.Repository.CharityRepository;
import com.example.bayt.Repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MaintenanceTeamService {

    private final MaintenanceTeamRepository maintenanceTeamRepository;
    private final CharityRepository charityRepository;
    private final MaintenanceContractRepository maintenanceContractRepository;
    private final AiService aiService;
    private final TicketRepository ticketRepository;

    public List<MaintenanceTeam> getAllMaintenanceTeams() {
        return maintenanceTeamRepository.findAll();
    }

    public void addMaintenanceTeam(MaintenanceTeam maintenanceTeam) {
        Charity charity = charityRepository.findCharityById(maintenanceTeam.getCharityId());
        if (charity == null) {
            throw new ApiException("Charity not found");
        }
        maintenanceTeamRepository.save(maintenanceTeam);
    }

    public void updateMaintenanceTeam(Integer id, MaintenanceTeam maintenanceTeam) {
        MaintenanceTeam oldMaintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(id);
        if (oldMaintenanceTeam == null) {
            throw new ApiException("MaintenanceTeam not found");
        }

        Charity charity = charityRepository.findCharityById(maintenanceTeam.getCharityId());
        if (charity == null) {
            throw new ApiException("Charity not found");
        }

        oldMaintenanceTeam.setSpecialization(maintenanceTeam.getSpecialization());
        oldMaintenanceTeam.setCharityId(maintenanceTeam.getCharityId());
        maintenanceTeamRepository.save(oldMaintenanceTeam);
    }

    public void deleteMaintenanceTeam(Integer id) {
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(id);
        if (maintenanceTeam == null) {
            throw new ApiException("MaintenanceTeam not found");
        }
        maintenanceTeamRepository.delete(maintenanceTeam);
    }

    public Double getCostsForMaintenanceTeam(Integer teamId) {
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(teamId);
        if (maintenanceTeam == null){
            throw new ApiException("MaintenanceTeam not found");
        }
        List<MaintenanceContract> maintenanceContract = maintenanceContractRepository.findAllByMaintenanceTeamId(teamId);
        if (maintenanceContract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        Double sum = 0.0;
        for (MaintenanceContract contract : maintenanceContract) {
            sum += contract.getCosts();
        }
        return sum;
    }

    public String getAiAdvice(Integer contractId){
        MaintenanceContract contract = maintenanceContractRepository.findMaintenanceContractById(contractId);
        if (contract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        Ticket ticket = ticketRepository.findTicketById(contract.getTicketId());
        if (ticket == null){
            throw new ApiException("Ticket not found");
        }
        aiService.setConversation("advice");
        return aiService.chat(ticket.getDiscerption());
    }


}