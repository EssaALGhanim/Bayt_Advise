package com.example.bayt.Repository;

import com.example.bayt.Model.Mosque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MosqueRepository extends JpaRepository<Mosque,Integer> {
    Mosque findMosqueById(Integer id);
}
