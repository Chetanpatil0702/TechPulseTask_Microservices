package com.cabservice.Service;


import com.cabservice.Entity.Cab;
import com.cabservice.Repository.CabRepository;
import com.commondtos.Enums.CommonStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CabService {

    private final CabRepository cabRepository;

    public CabService(CabRepository cabRepository) {
        this.cabRepository = cabRepository;
    }

    // CREATE
    public Cab createCab(Cab cab) {
        return cabRepository.save(cab);
    }

    // READ ALL
    public List<Cab> getAllCabs() {
        return cabRepository.findAll();
    }

    // READ BY ID
    public Optional<Cab> getCabById(UUID id) {
        return cabRepository.findById(id);
    }

//    // UPDATE
//    public Cab updateCab(UUID id, Cab updatedCab) {
//        return cabRepository.findById(id)
//                .map(cab -> {
//                    cab.setDriverId(updatedCab.getDriverId());
//                    cab.setRegistrationNumber(updatedCab.getRegistrationNumber());
//                    cab.setCabType(updatedCab.getCabType());
//                    cab.setCabStatus(updatedCab.getCabStatus());
//                    return cabRepository.save(cab);
//                })
//                .orElseThrow(() -> new RuntimeException("Cab not found with id: " + id));
//    }

    // DELETE
    public void deleteCab(UUID id) {
        cabRepository.deleteById(id);
    }

    public boolean existByRegistrationNumberAndCabStatus(String registrationNumber, CommonStatus commonStatus) {
        cabRepository.existsByRegistrationNumberAndCabStatus(registrationNumber, commonStatus);
        return false;
    }
}

