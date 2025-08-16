package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.*;
import com.example.bayt.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final MaintenanceTeamRepository maintenanceTeamRepository;
    private final MaintenanceContractRepository maintenanceContractRepository;
    private final AiService aiService;
    private final CharityRepository charityRepository;
    private final ZipCodeRepository zipCodeRepository;
    private final MosqueRepository mosqueRepository;



    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public void addTicket(Ticket ticket) {
        Mosque mosque = mosqueRepository.findMosqueById(ticket.getMosqueId());
        if (mosque == null) {
            throw new ApiException("Mosque not found");
        }
        aiService.setConversation("type_of_service");
        ticket.setStatus("pending");
        String aiResponse = "";
        if (ticket.getType_of_service().equalsIgnoreCase("other")){
            aiResponse = aiService.chat(ticket.getDiscerption());
            if ((aiResponse == null) || (!aiResponse.equalsIgnoreCase("electrical") && !aiResponse.equalsIgnoreCase("plumbing") && !aiResponse.equalsIgnoreCase("cleaning") && !aiResponse.equalsIgnoreCase("hvac") && !aiResponse.equalsIgnoreCase("sound_system") && !aiResponse.equalsIgnoreCase("lighting") && !aiResponse.equalsIgnoreCase("carpentry") && !aiResponse.equalsIgnoreCase("painting") && !aiResponse.equalsIgnoreCase("security") && !aiResponse.equalsIgnoreCase("supplies"))){
                aiResponse = "other";
            }
            ticket.setType_of_service(aiResponse);
        }
        aiService.setConversation("urgency_level");
        aiResponse = aiService.chat(ticket.getDiscerption());
        int urgencyLevel = Integer.parseInt(aiResponse.trim());
        ticket.setUrgency_level(urgencyLevel);
        if (urgencyLevel < 1 || urgencyLevel > 5){
            ticket.setUrgency_level(1);
        }
        ticketRepository.save(ticket);
    }

    public void updateTicket(Integer id, Ticket ticket) {
        Mosque mosque = mosqueRepository.findMosqueById(ticket.getMosqueId());
        if (mosque == null) {
            throw new ApiException("Mosque not found");
        }
        Ticket oldTicket = ticketRepository.findTicketById(id);
        if (oldTicket == null) {
            throw new ApiException("Ticket not found");
        }
        oldTicket.setStatus(ticket.getStatus());
        oldTicket.setDiscerption(ticket.getDiscerption());
        oldTicket.setType_of_service(ticket.getType_of_service());
        oldTicket.setUrgency_level(ticket.getUrgency_level());
        ticketRepository.save(oldTicket);
    }

    public void deleteTicket(Integer id) {
        Ticket ticket = ticketRepository.findTicketById(id);
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }
        ticketRepository.delete(ticket);
    }
    public void changeTicketStatus(Integer ticketId, String status) {
        if (!status.equalsIgnoreCase("pending") && !status.equalsIgnoreCase("in_progress") && !status.equalsIgnoreCase("resolved") && !status.equalsIgnoreCase("cancelled")){
            throw new ApiException("Invalid status");
        }
        Ticket ticket = ticketRepository.findTicketById(ticketId);
        if (ticket == null){
            throw new ApiException("Ticket not found");
        }
        if (ticket.getStatus().equalsIgnoreCase(status)){
            throw new ApiException("Ticket already has this status");
        }
        if (ticket.getStatus().equalsIgnoreCase("resolved")){
            throw new ApiException("Cannot change status from resolved, create a new ticket");
        }
        if (ticket.getStatus().equalsIgnoreCase("cancelled")){
            throw new ApiException("Cannot change status from cancelled, create a new ticket");
        }

        ticket.setStatus(status);
        ticketRepository.save(ticket);
    }

    public List<Ticket> getTicketsHandledByTeam(Integer maintenanceTeamId) {
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(maintenanceTeamId);
        if (maintenanceTeam == null){
            throw new ApiException("MaintenanceTeam not found");
        }
        List<MaintenanceContract> contracts = maintenanceContractRepository.findAllByMaintenanceTeamId(maintenanceTeamId);
        if (contracts == null){
            throw new ApiException("MaintenanceContract not found");
        }
        ArrayList<Ticket> tickets = new ArrayList<>();
        for (MaintenanceContract contract : contracts) {
            Ticket ticket = ticketRepository.findTicketById(contract.getTicketId());
            if(ticket != null){
                tickets.add(ticket);
            }
        }
        return tickets;
    }

    public List<Ticket> getTicketsByStatus(String status) {
        List<Ticket> tickets = ticketRepository.findAllByStatus(status);
        if (tickets == null){
            throw new ApiException("Ticket not found");
        }
        return tickets;
    }

    public List<Ticket> getAllPendingTicketsByUrgencyLevel(){
        List<Ticket> tickets1 = ticketRepository.getAllPendingWithUrgencyLevel(1);
        List<Ticket> tickets2 = ticketRepository.getAllPendingWithUrgencyLevel(2);
        List<Ticket> tickets3 = ticketRepository.getAllPendingWithUrgencyLevel(3);
        List<Ticket> tickets4 = ticketRepository.getAllPendingWithUrgencyLevel(4);
        List<Ticket> tickets5 = ticketRepository.getAllPendingWithUrgencyLevel(5);

        ArrayList<Ticket> allPendingTickets = new ArrayList<>();
        allPendingTickets.addAll(tickets5);
        allPendingTickets.addAll(tickets4);
        allPendingTickets.addAll(tickets3);
        allPendingTickets.addAll(tickets2);
        allPendingTickets.addAll(tickets1);
        if (allPendingTickets.isEmpty()){
            throw new ApiException("No pending tickets found");
        }
        return allPendingTickets;
        
    }

    public List<Ticket> getTicketsNeedingToBeAssignedToCharity(Integer charityId){
        Charity charity = charityRepository.findCharityById(charityId);
        if (charity == null){
            throw new ApiException("Charity not found");
        }
        List<ZipCode> zipCodes = zipCodeRepository.findAllByCharityId(charityId);
        if (zipCodes == null){
            throw new ApiException("ZipCodes not found under that charity");
        }
        List<Ticket> tickets = ticketRepository.findAllByStatus("pending");
        if (tickets == null){
            throw new ApiException("Tickets not found");
        }
        ArrayList<Ticket> ticketsNeedingToBeAssigned = new ArrayList<>();
        for (Ticket ticket : tickets){
            Mosque mosque = mosqueRepository.findMosqueById(ticket.getMosqueId());
            if (mosque == null){
                continue;
            }
            if (zipCodes.stream().anyMatch(zipCode -> Objects.equals(zipCode.getZipcode(), mosque.getZipcode()))){
                ticketsNeedingToBeAssigned.add(ticket);
            }
        }
        if (ticketsNeedingToBeAssigned.isEmpty()){
            throw new ApiException("No tickets need to be assigned to that charity");
        }
        return ticketsNeedingToBeAssigned;
    }




}
