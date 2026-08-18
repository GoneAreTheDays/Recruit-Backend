package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Career;
import com.example.demo.entity.Certificate;
import com.example.demo.entity.Education;
import com.example.demo.entity.Recruit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecruitResponse {

    private Recruit recruit;

    private List<Education> educations;

    private List<Career> careers;

    private List<Certificate> certificates;
}