package com.sasha.autobuysale.dto;

import com.sasha.autobuysale.enums.CarCondition;
import lombok.Data;

@Data
public class ResponseConditionDTO {
    private Long id;
    private String color;
    private String steeringWheel;
    private Integer ownerCount;
    private CarCondition carCondition;
}
