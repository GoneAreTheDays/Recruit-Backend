package com.example.demo.mapper;

import com.example.demo.entity.Career;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CareerMapper {

    List<Career> findByRecruitSeq(Long seq);

    void insertCareer(Career career);

    void updateCareer(Career career);

    void deleteCareer(Long carSeq);
    
    void deleteByRecruitSeq(Long seq);
}