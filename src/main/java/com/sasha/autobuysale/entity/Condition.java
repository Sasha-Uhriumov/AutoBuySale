package com.sasha.autobuysale.entity;

import com.sasha.autobuysale.enums.CarCondition;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Conditions")
public class Condition {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "color", length = 40, nullable = false)
    private String color;

    @Column(name = "steering_wheel", length = 20, nullable = false)
    private String steeringWheel;

    @Column(name = "owner_count", nullable = false)
    private Integer ownerCount;

    @Enumerated(EnumType.STRING)
    @Column(name = "car_condition", length = 10, nullable = false)
    private CarCondition carCondition;
}
