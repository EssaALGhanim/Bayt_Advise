package com.example.bayt.Repository;

import com.example.bayt.Model.ZipCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZipCodeRepository extends JpaRepository<ZipCode,Integer> {
    ZipCode findZipCodeById(Integer id);

    ZipCode findByCharityId(Integer charityId);

    List<ZipCode> findAllByCharityId(Integer charityId);

    ZipCode findByZipcode(String zipcode);
}
