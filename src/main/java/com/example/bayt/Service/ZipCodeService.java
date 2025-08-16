package com.example.bayt.Service;

import com.example.bayt.Api.ApiException;
import com.example.bayt.Model.ZipCode;
import com.example.bayt.Model.Charity;
import com.example.bayt.Repository.ZipCodeRepository;
import com.example.bayt.Repository.CharityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ZipCodeService {

    private final ZipCodeRepository zipCodeRepository;
    private final CharityRepository charityRepository;

    public List<ZipCode> getAllZipCodes() {
        return zipCodeRepository.findAll();
    }

    public void addZipCode(ZipCode zipCode) {
        Charity charity = charityRepository.findCharityById(zipCode.getCharityId());
        if (charity == null) {
            throw new ApiException("Charity not found");
        }

        zipCodeRepository.save(zipCode);
    }

    public void updateZipCode(Integer id, ZipCode zipCode) {
        ZipCode oldZipCode = zipCodeRepository.findZipCodeById(id);
        if (oldZipCode == null) {
            throw new ApiException("ZipCode not found");
        }

        Charity charity = charityRepository.findCharityById(zipCode.getCharityId());
        if (charity == null) {
            throw new ApiException("Charity not found");
        }

        oldZipCode.setZipcode(zipCode.getZipcode());
        oldZipCode.setCharityId(zipCode.getCharityId());
        zipCodeRepository.save(oldZipCode);
    }

    public void deleteZipCode(Integer id) {
        ZipCode zipCode = zipCodeRepository.findZipCodeById(id);
        if (zipCode == null) {
            throw new ApiException("ZipCode not found");
        }
        zipCodeRepository.delete(zipCode);
    }


}