package com.example.bayt.Controller;

import com.example.bayt.Api.ApiResponse;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/ticket")
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllTickets() {
        return ResponseEntity.status(HttpStatus.OK.value()).body(ticketService.getAllTickets());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTicket(@RequestBody @Valid Ticket ticket) {

        ticketService.addTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Ticket created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTicket(@PathVariable Integer id, @RequestBody @Valid Ticket ticket) {

        ticketService.updateTicket(id, ticket);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Ticket updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable Integer id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Ticket deleted successfully"));
    }

    @PutMapping("/update/status/{ticketId}/{status}")
    private ResponseEntity<?> changeTicketStatus(@PathVariable Integer ticketId, @PathVariable String status) {
        ticketService.changeTicketStatus(ticketId, status);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Ticket status updated successfully"));
    }

    @GetMapping("/get/handled-by-team/{teamId}")
    public ResponseEntity<?> getTicketsHandledByTeam(@PathVariable Integer teamId) {
        return ResponseEntity.status(HttpStatus.OK.value()).body(ticketService.getTicketsHandledByTeam(teamId));
    }

    @GetMapping("/get/by-status/{status}")
    public ResponseEntity<?> getTicketsByStatus(@PathVariable String status){
        return ResponseEntity.status(HttpStatus.OK.value()).body(ticketService.getTicketsByStatus(status));
    }

    @GetMapping("/get/by-urgency-level")
    public ResponseEntity<?> getAllPendingTicketsByUrgencyLevel(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(ticketService.getAllPendingTicketsByUrgencyLevel());
    }

    @GetMapping("/get/by-charity/{charityId}")
    public ResponseEntity<?> getTicketsNeedingToBeAssignedToCharity(@PathVariable Integer charityId){
        return ResponseEntity.status(HttpStatus.OK.value()).body(ticketService.getTicketsNeedingToBeAssignedToCharity(charityId));
    }


}