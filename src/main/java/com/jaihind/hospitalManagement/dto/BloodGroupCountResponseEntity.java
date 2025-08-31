package com.jaihind.hospitalManagement.dto;

import com.jaihind.hospitalManagement.entity.type.BloodGroupType;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class BloodGroupCountResponseEntity {
    private BloodGroupType bloodGroupType;
    private Long count;
}
