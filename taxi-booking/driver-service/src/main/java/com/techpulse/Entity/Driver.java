package com.techpulse.Entity;

import com.commondtos.Enums.CommonStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.UUID;



@Entity
@Table(name = "driver")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "driver_id")
    private UUID driverId;


    private String driverName;
    private String driverEmail;
    private String driverLocation;

    @Enumerated(EnumType.STRING)
    private CommonStatus driverStatus;

    // No-args constructor (required by JPA)
    public Driver() {}

    // All-args constructor (used by builder)
    private Driver(UUID driverId, String driverName, String driverEmail,
                   String driverLocation, CommonStatus driverStatus) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.driverEmail = driverEmail;
        this.driverLocation = driverLocation;
        this.driverStatus = driverStatus;
    }

    // Getters and setters
    public UUID getDriver_id() { return driverId; }
    public void setDriver_id(UUID driver_id) { this.driverId = driver_id; }
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getDriverEmail() { return driverEmail; }
    public void setDriverEmail(String driverEmail) { this.driverEmail = driverEmail; }
    public String getDriverLocation() { return driverLocation; }
    public void setDriverLocation(String driverLocation) { this.driverLocation = driverLocation; }
    public CommonStatus getDriverStatus() { return driverStatus; }
    public void setDriverStatus(CommonStatus driverStatus) { this.driverStatus = driverStatus; }

    // Manual builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID driver_id;
        private String driverName;
        private String driverEmail;
        private String driverLocation;
        private CommonStatus driverStatus;

        public Builder driver_id(UUID driver_id) {
            this.driver_id = driver_id;
            return this;
        }

        public Builder driverName(String driverName) {
            this.driverName = driverName;
            return this;
        }

        public Builder driverEmail(String driverEmail) {
            this.driverEmail = driverEmail;
            return this;
        }

        public Builder driverLocation(String driverLocation) {
            this.driverLocation = driverLocation;
            return this;
        }

        public Builder driverStatus(CommonStatus driverStatus) {
            this.driverStatus = driverStatus;
            return this;
        }

        public Driver build() {
            return new Driver(driver_id, driverName, driverEmail, driverLocation, driverStatus);
        }
    }
}
