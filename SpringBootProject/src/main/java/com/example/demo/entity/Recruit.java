package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Recruit {

    private Long seq;

    private String name;

    private String birth;

    private String gender;

    private String phone;

    private String email;

    private String addr;

    private String location;

    private String workType;

    private Integer submit;
}