package com.example.demo.service;

import com.example.demo.dto.RecruitResponse;
import com.example.demo.dto.RecruitSaveRequest;
import com.example.demo.entity.Recruit;

public interface RecruitService {

    // 로그인
    Recruit login(String name, String phone);

    // 지원서 조회
    RecruitResponse getApplication(Long seq);

    // 지원서 저장
    void saveApplication(RecruitSaveRequest request);

    // 제출
    void submit(Long seq);    
}