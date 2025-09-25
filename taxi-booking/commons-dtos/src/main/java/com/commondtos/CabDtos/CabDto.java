package com.commondtos.CabDtos;

import com.commondtos.CabEnums.CabTypes;
import lombok.Data;

@Data
public class CabDto {


    private String registrationNumber;

    private CabTypes cabType;




    public String getRegistrationNumber(){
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
