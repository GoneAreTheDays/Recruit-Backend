package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Career {

    private Long carSeq;

    // RECRUIT.SEQ(FK)
    private Long seq;

    private String compName;

    private String location;

    private String startPeriod;        

    private String endPeriod;

    private String task;    
}