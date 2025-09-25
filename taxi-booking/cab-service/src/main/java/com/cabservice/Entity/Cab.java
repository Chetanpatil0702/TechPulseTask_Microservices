package com.cabservice.Entity;

import com.commondtos.CabEnums.CabTypes;
import com.commondtos.Enums.CommonStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;



@Entity
@Table(name = "cab")
public class Cab {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cab_id")
    private UUID cabId;

    @Column(name = "driver_id")
    private UUID driverId;

    @Column(name = "registration_number")
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "cab_type")
    private CabTypes cabType;

    @Enumerated(EnumType.STRING)
    @Column(name = "cab_status")
    private CommonStatus cabStatus;

    // No-args constructor
    public Cab() {
    }

    // All-args constructor
    public Cab(UUID cabId, UUID driverId, String registrationNumber, CabTypes cabType, CommonStatus cabStatus) {
        this.cabId = cabId;
        this.driverId = driverId;
        this.registrationNumber = registrationNumber;
        this.cabType = cabType;
        this.cabStatus = cabStatus;
    }

    // Getters and setters
    public UUID getCabId() {
        return cabId;
    }

    public void setCabId(UUID cabId) {
        this.cabId = cabId;
    }

    public UUID getDriverId() {
        return driverId;
    }

    public void setDriverId(UUID driverId) {
        this.driverId = driverId;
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

    public CommonStatus getCabStatus() {
        return cabStatus;
    }

    public void setCabStatus(CommonStatus cabStatus) {
        this.cabStatus = cabStatus;
    }

    // Optional: toString method
    @Override
    public String toString() {
        return "Cab{" +
                "cabId=" + cabId +
                ", driverId=" + driverId +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", cabType=" + cabType +
                ", cabStatus=" + cabStatus +
                '}';
    }

    // Manual builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID cabId;
        private UUID driverId;
        private String registrationNumber;
        private CabTypes cabType;
        private CommonStatus cabStatus;

        public Builder cabId(UUID cabId) {
            this.cabId = cabId;
            return this;
        }

        public Builder driverId(UUID driverId) {
            this.driverId = driverId;
            return this;
        }

        public Builder registrationNumber(String registrationNumber) {
            this.registrationNumber = registrationNumber;
            return this;
        }

        public Builder cabType(CabTypes cabType) {
            this.cabType = cabType;
            return this;
        }

        public Builder cabStatus(CommonStatus cabStatus) {
            this.cabStatus = cabStatus;
            return this;
        }

        public Cab build() {
            return new Cab(cabId, driverId, registrationNumber, cabType, cabStatus);
        }
    }
}
