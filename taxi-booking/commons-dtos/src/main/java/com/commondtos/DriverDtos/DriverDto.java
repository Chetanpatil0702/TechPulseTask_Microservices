package com.commondtos.DriverDtos;

import com.commondtos.CabDtos.CabDto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class DriverDto {
    private String driverName;
    private String driverEmail;
    private String driverLocation;
    private CabDto cabDto;
}