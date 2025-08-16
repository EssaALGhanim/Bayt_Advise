package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.Mosque;
import com.example.bayt.Model.MosqueAdmin;
import com.example.bayt.Model.Ticket;
import com.example.bayt.Repository.MosqueRepository;
import com.example.bayt.Repository.MosqueAdminRepository;
import com.example.bayt.Repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MosqueService {

    private final MosqueRepository mosqueRepository;
    private final TicketRepository ticketRepository;
    private final MosqueAdminRepository mosqueAdminRepository;

    public List<Mosque> getAllMosques() {
        return mosqueRepository.findAll();
    }

    public void addMosque(Mosque mosque) {
        MosqueAdmin mosqueAdmin = mosqueAdminRepository.findMosqueAdminById(mosque.getAdminId());
        if (mosqueAdmin == null) {
            throw new ApiException("MosqueAdmin not found");
        }
        mosqueRepository.save(mosque);
    }

    public void updateMosque(Integer id, Mosque mosque) {
        Mosque oldMosque = mosqueRepository.findMosqueById(id);
        if (oldMosque == null) {
            throw new ApiException("Mosque not found");
        }

        MosqueAdmin mosqueAdmin = mosqueAdminRepository.findMosqueAdminById(mosque.getAdminId());
        if (mosqueAdmin == null) {
            throw new ApiException("MosqueAdmin not found");
        }

        oldMosque.setName(mosque.getName());
        oldMosque.setRegistration_number(mosque.getRegistration_number());
        oldMosque.setZipcode(mosque.getZipcode());
        oldMosque.setAdminId(mosque.getAdminId());
        mosqueRepository.save(oldMosque);
    }

    public void deleteMosque(Integer id) {
        Mosque mosque = mosqueRepository.findMosqueById(id);
        if (mosque == null) {
            throw new ApiException("Mosque not found");
        }
        mosqueRepository.delete(mosque);
    }

    public void changeMosqueAdmin(Integer mosqueId, Integer mosqueAdminId) {
        MosqueAdmin newMosqueAdmin = mosqueAdminRepository.findMosqueAdminById(mosqueAdminId);
        if (newMosqueAdmin == null) {
            throw new ApiException("MosqueAdmin not found");
        }
        Mosque mosque = mosqueRepository.findMosqueById(mosqueId);
        if (mosque == null) {
            throw new ApiException("Mosque not found");
        }
        mosque.setAdminId(newMosqueAdmin.getId());
        mosqueRepository.save(mosque);
        mosqueAdminRepository.save(newMosqueAdmin);
    }

    public List<Mosque> getSortedMosquesByNumberOfTickets() {
        List<Mosque> mosques = mosqueRepository.findAll();
        for (int i = 0; i < mosques.size() - 1; i++) {
            for (int j = 0; j < mosques.size() - i - 1; j++) {
                int tickets1 = ticketRepository.findByMosqueId(mosques.get(j).getId()).size();
                int tickets2 = ticketRepository.findByMosqueId(mosques.get(j + 1).getId()).size();
                if (tickets1 < tickets2) {
                    Mosque temp = mosques.get(j);
                    mosques.set(j, mosques.get(j + 1));
                    mosques.set(j + 1, temp);
                }
            }
        }
        return mosques;
    }


}