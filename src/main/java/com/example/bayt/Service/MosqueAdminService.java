package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.MosqueAdmin;
import com.example.bayt.Repository.MosqueAdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MosqueAdminService {

    private final MosqueAdminRepository mosqueAdminRepository;

    public List<MosqueAdmin> getAllMosqueAdmins() {
        return mosqueAdminRepository.findAll();
    }

    public void addMosqueAdmin(MosqueAdmin mosqueAdmin) {
        mosqueAdminRepository.save(mosqueAdmin);
    }

    public void updateMosqueAdmin(Integer id, MosqueAdmin mosqueAdmin) {
        MosqueAdmin oldMosqueAdmin = mosqueAdminRepository.findMosqueAdminById(id);
        if (oldMosqueAdmin == null) {
            throw new ApiException("MosqueAdmin not found");
        }
        oldMosqueAdmin.setName(mosqueAdmin.getName());
        oldMosqueAdmin.setEmail(mosqueAdmin.getEmail());
        oldMosqueAdmin.setPhone(mosqueAdmin.getPhone());
        oldMosqueAdmin.setNational_id(mosqueAdmin.getNational_id());
        mosqueAdminRepository.save(oldMosqueAdmin);
    }

    public void deleteMosqueAdmin(Integer id) {
        MosqueAdmin mosqueAdmin = mosqueAdminRepository.findMosqueAdminById(id);
        if (mosqueAdmin == null) {
            throw new ApiException("MosqueAdmin not found");
        }
        mosqueAdminRepository.delete(mosqueAdmin);
    }
}
