package com.example.demo.mapper;

import com.example.demo.entity.Recruit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RecruitMapper {

    Recruit login(
            @Param("name") String name,
            @Param("phone") String phone
    );

    Recruit findBySeq(Long seq);

    void insertRecruit(Recruit recruit);

    void updateRecruit(Recruit recruit);
    
    void submit(Long seq);
}