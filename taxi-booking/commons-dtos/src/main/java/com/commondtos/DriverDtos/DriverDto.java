package com.commondtos.DriverDtos;


import com.commondtos.CabDtos.CabDto;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DriverDto {

    private String driverName;

    private String driverEmail;

    private String driverLocation;

    private CabDto cabDto;


    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverEmail() {
        return driverEmail;
    }

    public void setDriverEmail(String driverEmail) {
        this.driverEmail = driverEmail;
    }

    public String getDriverLocation() {
        return driverLocation;
    }

    public void setDriverLocation(String driverLocation) {
        this.driverLocation = driverLocation;
    }

    public CabDto getCabDto() {
        return cabDto;
    }

    public void setCabDto(CabDto cabDto) {
        this.cabDto = cabDto;
    }
}
