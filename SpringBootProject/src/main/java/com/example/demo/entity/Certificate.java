package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Certificate {

    private Long certSeq;

    // RECRUIT.SEQ(FK)
    private Long seq;

    private String qualifiName;

    private String acquDate;

    private String organizeName;
}