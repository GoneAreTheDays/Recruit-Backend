package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Education {

    private Long eduSeq;

    // RECRUIT.SEQ(FK)
    private Long seq;

    private String schoolName;

    private String division;

    private String startPeriod;

    private String endPeriod;

    private String major;

    private String grade;

    private String location;
}