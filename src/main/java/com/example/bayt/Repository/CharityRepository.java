package com.example.bayt.Repository;


import com.example.bayt.Model.Charity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharityRepository extends JpaRepository<Charity,Integer> {
    Charity findCharityById(Integer id);
}
