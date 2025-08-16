package com.example.bayt.Repository;

import com.example.bayt.Model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Integer> {
    Ticket findTicketById(Integer id);


    List<Ticket> findAllByStatus(String status);
    @Query("SELECT t FROM Ticket t WHERE t.status = 'pending' AND t.urgency_level = ?1")
    List<Ticket> getAllPendingWithUrgencyLevel(Integer urgencyLevel);

    List<Ticket> findByMosqueId(Integer mosqueId);
}
