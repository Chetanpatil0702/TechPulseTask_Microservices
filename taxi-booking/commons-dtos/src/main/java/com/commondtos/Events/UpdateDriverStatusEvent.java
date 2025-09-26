package com.commondtos.Events;

import com.commondtos.Enums.CommonStatus;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class UpdateDriverStatusEvent {
    private UUID driverId;
    private CommonStatus driverStatus;
}