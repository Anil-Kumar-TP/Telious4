package com.telious4.telious4.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {

    private Long id;
    private String memberName;
    private String planName;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean active;
}
