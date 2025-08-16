package com.example.bayt.Repository;

import com.example.bayt.Model.MosqueAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MosqueAdminRepository extends JpaRepository<MosqueAdmin,Integer> {
    MosqueAdmin findMosqueAdminById(Integer id);
}
