package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.*;
import com.example.bayt.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Contract;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class CharityService {

    private final CharityRepository charityRepository;
    private final MaintenanceTeamRepository maintenanceTeamRepository;
    private final MaintenanceTeamService maintenanceTeamService;
    private final ZipCodeRepository zipCodeRepository;
    private final TicketRepository ticketRepository;
    private final MaintenanceContractRepository maintenanceContractRepository;
    private final MaintenanceContractService maintenanceContractService;
    private final MosqueRepository mosqueRepository;
    private final AiService aiService;

    public List<Charity> getAllCharities() {
        return charityRepository.findAll();
    }

    public void addCharity(Charity charity) {
        charityRepository.save(charity);
    }

    public void updateCharity(Integer id, Charity charity) {
        Charity oldCharity = charityRepository.findCharityById(id);
        if (oldCharity == null) {
            throw new ApiException("Charity not found");
        }
        oldCharity.setName(charity.getName());
        oldCharity.setRegistration_number(charity.getRegistration_number());
        charityRepository.save(oldCharity);
    }

    public void deleteCharity(Integer id) {
        Charity charity = charityRepository.findCharityById(id);
        if (charity == null) {
            throw new ApiException("Charity not found");
        }
        charityRepository.delete(charity);
    }

    public Double getAllCharityCosts(Integer id) {
        Charity charity = charityRepository.findCharityById(id);
        if (charity == null) {
            throw new ApiException("Charity not found");
        }
        List<MaintenanceTeam> maintenanceTeams = maintenanceTeamRepository.findAllByCharityId(charity.getId());
        if (maintenanceTeams == null) {
            throw new ApiException("MaintenanceTeams not found under that charity");
        }
        double sum = 0.0;
        for (MaintenanceTeam maintenanceTeam : maintenanceTeams){
            sum += maintenanceTeamService.getCostsForMaintenanceTeam(maintenanceTeam.getId());
        }
        return sum;
    }

    public Charity getCharityThatCoversZipcode(String zipcode){
        ZipCode zipCode = zipCodeRepository.findByZipcode(zipcode);
        if (zipCode == null){
            throw new ApiException("ZipCode not found");
        }
        Charity charity = charityRepository.findCharityById(zipCode.getCharityId());
        if (charity == null){
            throw new ApiException("Charity not found");
        }
        return charity;
    }

    public void startContract(Integer ticketId,Integer charityId){
        Ticket ticket = ticketRepository.findTicketById(ticketId);
        if (ticket == null){
            throw new ApiException("Ticket not found");
        }
        Charity charity = charityRepository.findCharityById(charityId);
        if (charity == null){
            throw new ApiException("Charity not found");
        }
        Mosque mosque = mosqueRepository.findMosqueById(ticket.getMosqueId());
        if (mosque == null){
            throw new ApiException("Mosque not found");
        }
        if (getCharityThatCoversZipcode(mosque.getZipcode()) != charity){
            throw new ApiException("This mosque is not covered by that charity");
        }
        String type_of_service = ticket.getType_of_service();
        if (type_of_service.equalsIgnoreCase("other")){
            throw new ApiException("Can't decide the type of service, please specify it in the ticket");
        }

        MaintenanceContract maintenanceContract = new MaintenanceContract();

        if (type_of_service.equalsIgnoreCase("supplies")){
            MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findBySpecializationAndCharityId("DELIVERY",charityId);
            if (maintenanceTeam == null){
                throw new ApiException("No maintenance team found for that specialization");
            }
            maintenanceContract.setMaintenanceTeamId(maintenanceTeam.getId());
        }
        else {
            MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findBySpecializationAndCharityId(type_of_service,charityId);
            if (maintenanceTeam == null){
                throw new ApiException("No maintenance team found for that specialization");
            }
            maintenanceContract.setMaintenanceTeamId(maintenanceTeam.getId());
        }
        aiService.setConversation("estimate_time");
        int estimateTime = Integer.parseInt(aiService.chat(ticket.getDiscerption()));
        if (estimateTime < 1 ){
            estimateTime = 3;
        }
        maintenanceContract.setTicketId(ticketId);
        maintenanceContract.setCosts(0.0);
        maintenanceContract.setStart_date(LocalDateTime.now());
        maintenanceContract.setEnd_date(LocalDateTime.now().plusDays(estimateTime));
        maintenanceContractService.addMaintenanceContract(maintenanceContract);
        ticket.setStatus("in_progress");
        ticketRepository.save(ticket);
    }

    public void changeMaintenanceTeam(Integer contractId, Integer teamId){
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(contractId);
        if (maintenanceContract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(teamId);
        if (maintenanceTeam == null){
            throw new ApiException("MaintenanceTeam not found");
        }
        MaintenanceTeam oldMaintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(maintenanceContract.getMaintenanceTeamId());
        if (!Objects.equals(maintenanceTeam.getCharityId(), oldMaintenanceTeam.getCharityId())){
            throw new ApiException("Can't change to a maintenance team from a different charity");
        }
        maintenanceContract.setMaintenanceTeamId(maintenanceTeam.getId());
        maintenanceContractRepository.save(maintenanceContract);
    }

    public void delayContract(Integer contractId, Integer days){
        MaintenanceContract maintenanceContract = maintenanceContractRepository.findMaintenanceContractById(contractId);
        if (maintenanceContract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        maintenanceContract.setEnd_date(LocalDateTime.now().plusDays(days));
        maintenanceContractRepository.save(maintenanceContract);
    }



    public Double CharityAvgResponseTimeInHours(Integer charityId){
        Charity charity = charityRepository.findCharityById(charityId);
        if (charity == null){
            throw new ApiException("Charity not found");
        }
        List<MaintenanceTeam> maintenanceTeams = maintenanceTeamRepository.findAllByCharityId(charityId);
        ArrayList<Double> responseTimes = new ArrayList<>();
        for (MaintenanceTeam maintenanceTeam : maintenanceTeams){
            List<MaintenanceContract> maintenanceContracts = maintenanceContractRepository.findAllByMaintenanceTeamId(maintenanceTeam.getId());
            if (maintenanceContracts == null){
                continue;
            }
            for (MaintenanceContract maintenanceContract : maintenanceContracts){
                Ticket ticket = ticketRepository.findTicketById(maintenanceContract.getTicketId());
                if (ticket == null){
                    continue;
                }
                LocalDateTime startDate = maintenanceContract.getCreated_at();
                LocalDateTime endDate = ticket.getCreated_at();
                responseTimes.add((double) Duration.between(startDate, endDate).toHours());
            }
        }
        if (responseTimes.isEmpty()){
            throw new ApiException("No contracts found under that charity");
        }
        return responseTimes.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }


}