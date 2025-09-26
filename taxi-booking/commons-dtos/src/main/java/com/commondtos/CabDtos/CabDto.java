package com.commondtos.CabDtos;

import com.commondtos.CabEnums.CabTypes;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class CabDto {
    private String registrationNumber;
    private CabTypes cabType;
}
