package com.sasha.autobuysale.dto;

import com.sasha.autobuysale.enums.CarCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateConditionDTO {

    @Size(max = 40, message = "Max 40 characters")
    @NotBlank(message = "Color must be not blank")
    private String color;

    @Size(max = 20, message = "Max 20 characters")
    @NotBlank(message = "Steering wheel must be not blank")
    private String steeringWheel;

    @NotNull(message = "Owner count must be not null")
    private Integer ownerCount;

    @Size(max = 10, message = "Max 10 characters")
    @NotNull(message = "Car condition must be not null")
    private CarCondition carCondition;
}
