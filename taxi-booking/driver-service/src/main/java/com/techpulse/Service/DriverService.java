package com.techpulse.Service;

import com.commondtos.DriverDtos.DriverDto;
import com.commondtos.Enums.CommonStatus;
import com.commondtos.Events.CabEvent;
import com.techpulse.Entity.Driver;
import com.techpulse.Repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DriverService {


    private final DriverRepository driverRepository;

    private  KafkaTemplate<String, CabEvent> cabEventKafkaTemplate;

    private final String ADD_CAB_EVENTS = "add-cab-event";


    @Autowired
    public DriverService(DriverRepository driverRepository, KafkaTemplate<String, CabEvent> cabEventKafkaTemplate) {
        this.driverRepository = driverRepository;
        this.cabEventKafkaTemplate = cabEventKafkaTemplate;
    }


    // CREATE
    public String createDriver(DriverDto dto) {

        Driver driver = driverRepository.save(Driver.builder()
                .driverName(dto.getDriverName())
                .driverEmail(dto.getDriverEmail())
                .driverLocation(dto.getDriverLocation())
                .driverStatus(CommonStatus.PENDING)
                .build());

        CabEvent cabEvent = new CabEvent();
        cabEvent.setDriverID(driver.getDriver_id());
        cabEvent.setCabType(dto.getCabDto().getCabType());
        cabEvent.setRegistrationNumber(dto.getCabDto().getRegistrationNumber());

         cabEventKafkaTemplate.send(ADD_CAB_EVENTS, cabEvent);
        return "Driver details::"+driver.getDriver_id()+" is processed";
    }

    // READ ALL
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // READ BY ID
    public Optional<Driver> getDriverById(UUID id) {
        return driverRepository.findById(id);
    }

    // UPDATE
    public Driver updateDriver(UUID id, Driver updatedDriver) {
        return driverRepository.findById(id)
                .map(driver -> {
                    driver.setDriverName(updatedDriver.getDriverName());
                    driver.setDriverEmail(updatedDriver.getDriverEmail());
                    driver.setDriverLocation(updatedDriver.getDriverLocation());
                    driver.setDriverStatus(updatedDriver.getDriverStatus());
                    return driverRepository.save(driver);
                })
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
    }

    // DELETE
    public void deleteDriver(UUID id) {
        driverRepository.deleteById(id);
    }

    @Transactional
    public int updateDriverStatus(UUID driverId, CommonStatus driverStatus) {

        return driverRepository.updateDriverStatus(driverId, driverStatus);

    }
}
