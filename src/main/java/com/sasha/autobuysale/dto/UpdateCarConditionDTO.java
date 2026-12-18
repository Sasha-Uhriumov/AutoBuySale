package com.sasha.autobuysale.dto;

import com.sasha.autobuysale.enums.CarCondition;
import lombok.Data;

@Data
public class UpdateCarConditionDTO {

    private String color;
    private String steeringWheel;
    private Integer ownerCont;
    private CarCondition carCondition;
}
