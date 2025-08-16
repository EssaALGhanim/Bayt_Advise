package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.MaintenanceContract;
import com.example.bayt.Model.MaintenanceTeam;
import com.example.bayt.Model.Rating;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Repository.MaintenanceContractRepository;
import com.example.bayt.Repository.MaintenanceTeamRepository;
import com.example.bayt.Repository.RatingRepository;
import com.example.bayt.Repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final TicketRepository ticketRepository;
    private final MaintenanceContractRepository maintenanceContractRepository;
    private final MaintenanceTeamRepository maintenanceTeamRepository;

    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }

    public void addRating(Rating rating) {
        Ticket ticket = ticketRepository.findTicketById(rating.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }
        if(!ticket.getStatus().equalsIgnoreCase("resolved") && !ticket.getStatus().equalsIgnoreCase("cancelled")){
            throw new ApiException("Rating can't be added before the ticket is resolved or cancelled");
        }
        ratingRepository.save(rating);
    }

    public void updateRating(Integer id, Rating rating) {
        Rating oldRating = ratingRepository.findRatingById(id);
        if (oldRating == null) {
            throw new ApiException("Rating not found");
        }

        Ticket ticket = ticketRepository.findTicketById(rating.getTicketId());
        if (ticket == null) {
            throw new ApiException("Ticket not found");
        }

        oldRating.setValue(rating.getValue());
        oldRating.setComment(rating.getComment());
        oldRating.setTicketId(rating.getTicketId());
        ratingRepository.save(oldRating);
    }

    public void deleteRating(Integer id) {
        Rating rating = ratingRepository.findRatingById(id);
        if (rating == null) {
            throw new ApiException("Rating not found");
        }
        ratingRepository.delete(rating);
    }

    public double getAverageRatingForMaintenanceTeam(Integer teamId) {
        MaintenanceTeam maintenanceTeam = maintenanceTeamRepository.findMaintenanceTeamById(teamId);
        if (maintenanceTeam == null){
            throw new ApiException("MaintenanceTeam not found");
        }
        List<MaintenanceContract> maintenanceContract = maintenanceContractRepository.findAllByMaintenanceTeamId(teamId);
        if (maintenanceContract == null){
            throw new ApiException("MaintenanceContract not found");
        }
        ArrayList<Rating> ratings = new ArrayList<>();
        int size = maintenanceContract.size();
        for (MaintenanceContract contract : maintenanceContract) {
            Rating contractRatings = ratingRepository.findRatingById(contract.getTicketId());
            if (contractRatings == null){
                size--;
                continue;
            }
            ratings.add(contractRatings);
        }
        double sum = 0;
        for (Rating rating : ratings) {
            sum += rating.getValue();
        }
        return sum / size;
    }

}