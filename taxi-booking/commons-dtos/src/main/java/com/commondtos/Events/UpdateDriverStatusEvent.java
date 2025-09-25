package com.commondtos.Events;

import com.commondtos.Enums.CommonStatus;
import lombok.*;

import java.util.UUID;




;

public class UpdateDriverStatusEvent {

    private UUID driverId;
    private CommonStatus driverStatus;

    // Private constructor for builder
    private UpdateDriverStatusEvent(Builder builder) {
        this.driverId = builder.driverId;
        this.driverStatus = builder.driverStatus;
    }

    // Getters
    public UUID getDriverId() {
        return driverId;
    }

    public CommonStatus getDriverStatus() {
        return driverStatus;
    }

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID driverId;
        private CommonStatus driverStatus;

        public Builder driverId(UUID driverId) {
            this.driverId = driverId;
            return this;
        }

        public Builder driverStatus(CommonStatus driverStatus) {
            this.driverStatus = driverStatus;
            return this;
        }

        public UpdateDriverStatusEvent build() {
            return new UpdateDriverStatusEvent(this);
        }
    }

    @Override
    public String toString() {
        return "UpdateDriverStatusEvent{" +
                "driverId=" + driverId +
                ", driverStatus=" + driverStatus +
                '}';
    }
}
