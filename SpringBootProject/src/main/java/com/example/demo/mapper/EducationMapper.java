package com.example.demo.mapper;

import com.example.demo.entity.Education;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EducationMapper {

    List<Education> findByRecruitSeq(Long seq);

    void insertEducation(Education education);

    void updateEducation(Education education);

    void deleteEducation(Long eduSeq);
    
    void deleteByRecruitSeq(Long seq);
}