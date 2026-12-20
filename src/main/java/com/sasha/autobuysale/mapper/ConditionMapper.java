package com.sasha.autobuysale.mapper;

import com.sasha.autobuysale.dto.CreateConditionDTO;
import com.sasha.autobuysale.dto.ResponseConditionDTO;
import com.sasha.autobuysale.dto.UpdateCarConditionDTO;
import com.sasha.autobuysale.entity.Condition;

public class ConditionMapper {

    public static Condition toEntity(CreateConditionDTO createConditionDTO) {
        Condition condition = new Condition();

        condition.setColor(createConditionDTO.getColor());
        condition.setSteeringWheel(createConditionDTO.getSteeringWheel());
        condition.setOwnerCount(createConditionDTO.getOwnerCount());
        condition.setCarCondition(createConditionDTO.getCarCondition());

        return condition;
    }

    public static ResponseConditionDTO fromEntity(Condition condition) {
        ResponseConditionDTO responseConditionDTO = new ResponseConditionDTO();

        responseConditionDTO.setId(condition.getId());
        responseConditionDTO.setColor(condition.getColor());
        responseConditionDTO.setSteeringWheel(condition.getSteeringWheel());
        responseConditionDTO.setOwnerCount(condition.getOwnerCount());
        responseConditionDTO.setCarCondition(condition.getCarCondition());

        return responseConditionDTO;
    }

    public static void updateCarCondition(Condition condition, UpdateCarConditionDTO updateCarConditionDTO) {

        if (updateCarConditionDTO.getColor() != null && !updateCarConditionDTO.getColor().isBlank()) {
            condition.setColor(updateCarConditionDTO.getColor());
        }
        if (updateCarConditionDTO.getSteeringWheel() != null && !updateCarConditionDTO.getSteeringWheel().isBlank()) {
            condition.setSteeringWheel(updateCarConditionDTO.getSteeringWheel());
        }
        if (updateCarConditionDTO.getOwnerCont() != null) {
            condition.setOwnerCount(updateCarConditionDTO.getOwnerCont());
        }
        if (updateCarConditionDTO.getCarCondition() != null) {
            condition.setCarCondition(updateCarConditionDTO.getCarCondition());
        }
    }
}
