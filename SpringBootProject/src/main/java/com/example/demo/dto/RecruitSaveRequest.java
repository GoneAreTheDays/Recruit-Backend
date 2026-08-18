package com.example.demo.dto;

import java.util.List;

import com.example.demo.entity.Career;
import com.example.demo.entity.Certificate;
import com.example.demo.entity.Education;
import com.example.demo.entity.Recruit;

import lombok.Data;

@Data
public class RecruitSaveRequest {

    private Recruit recruit;

    private List<Education> educations;

    private List<Career> careers;

    private List<Certificate> certificates;
}