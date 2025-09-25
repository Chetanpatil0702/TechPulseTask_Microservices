package com.techpulse.Listener;

import com.commondtos.Events.UpdateDriverStatusEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpulse.Service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DriverListener {

    private final String UPDATE_DRIVER_EVENT = "update_driver_event";

    private DriverService driverService;

    @Autowired
    public DriverListener(DriverService driverService)
    {
        this.driverService = driverService;
    }

    @KafkaListener(topics = UPDATE_DRIVER_EVENT, groupId = "cab-group")
    public void updateDriverEvent(String event) throws JsonProcessingException {
        UpdateDriverStatusEvent statusEvent = new ObjectMapper().readValue(event, UpdateDriverStatusEvent.class);
        driverService.updateDriverStatus(statusEvent.getDriverId(), statusEvent.getDriverStatus());
    }
}
