package com.bloodbank.management.service;

import com.bloodbank.management.entity.Donor;
import com.bloodbank.management.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    public List<Donor> findAllDonors() {
        return donorRepository.findAll();
    }

    public Optional<Donor> findDonorById(Long id) {
        return donorRepository.findById(id);
    }

    public Donor saveDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    public List<Donor> searchByBloodType(String bloodType) {
        if (bloodType == null || bloodType.isEmpty()) {
            return findAllDonors();
        }
        return donorRepository.findByBloodTypeContaining(bloodType);
    }
}
