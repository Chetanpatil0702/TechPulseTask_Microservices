package com.cabservice.Listener;

import com.cabservice.Entity.Cab;
import com.cabservice.Service.CabService;
import com.commondtos.Enums.CommonStatus;
import com.commondtos.Events.CabEvent;
import com.commondtos.Events.UpdateDriverStatusEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CabListener {

    private final String UPDATE_DRIVER_EVENT = "update_driver_event";

    private CabService cabService;

    private KafkaTemplate<String, UpdateDriverStatusEvent> updateDriverStatusEventKafkaTemplate;

    @Autowired
    public  CabListener(CabService cabService, KafkaTemplate<String, UpdateDriverStatusEvent> updateDriverStatusEventKafkaTemplate){
        this.cabService = cabService;
        this.updateDriverStatusEventKafkaTemplate = updateDriverStatusEventKafkaTemplate;
    }

    private final String ADD_CAB_EVENTS = "add-cab-event";

    @KafkaListener(topics = ADD_CAB_EVENTS, groupId = "driver-group")
    public void addCabEventDetails(String event) throws JsonProcessingException {
        CabEvent  cabEvent = new ObjectMapper().readValue(event, CabEvent.class);
        boolean cabExists = cabService.existByRegistrationNumberAndCabStatus(cabEvent.getRegistrationNumber(), CommonStatus.SUCCESS);
        CommonStatus commonStatus = CommonStatus.SUCCESS;
        if(cabExists)
        {
            //Update the cab details this failed status

            commonStatus = CommonStatus.FAILED;
        }

        saveCabDetailsAndUpadteDriverEvent(cabEvent, commonStatus);



        System.out.println(cabEvent);
    }

    private void saveCabDetailsAndUpadteDriverEvent(CabEvent cabEvent, CommonStatus commonStatus) {
        Cab cab = saveCabDetails(cabEvent, commonStatus);
        updateDriverEvent(cab, commonStatus);

    }

    private void updateDriverEvent(Cab cab, CommonStatus driverStatus) {
        UpdateDriverStatusEvent statusEvent =  UpdateDriverStatusEvent.builder()
                .driverId(cab.getDriverId())
                .driverStatus(driverStatus)
                .build();

        updateDriverStatusEventKafkaTemplate.send(UPDATE_DRIVER_EVENT, statusEvent);
    }

    private Cab saveCabDetails(CabEvent cabEvent, CommonStatus commonStatus) {

        return cabService.createCab(Cab.builder()
                        .driverId(cabEvent.getDriverID())
                        .registrationNumber(cabEvent.getRegistrationNumber())
                        .cabType(cabEvent.getCabType())
                        .cabStatus(commonStatus)
                .build());
    }

}
