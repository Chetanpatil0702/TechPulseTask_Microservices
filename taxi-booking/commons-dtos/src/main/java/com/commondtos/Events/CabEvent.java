package com.commondtos.Events;

import com.commondtos.CabEnums.CabTypes;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class CabEvent {

    private UUID driverID;

    private String registrationNumber;

    private CabTypes cabType;

    public UUID getDriverID() {
        return driverID;
    }

    public void setDriverID(UUID driverID) {
        this.driverID = driverID;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public CabTypes getCabType() {
        return cabType;
    }

    public void setCabType(CabTypes cabType) {
        this.cabType = cabType;
    }
}
