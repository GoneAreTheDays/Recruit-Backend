package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RecruitResponse;
import com.example.demo.dto.RecruitSaveRequest;

import com.example.demo.entity.Recruit;
import com.example.demo.service.RecruitService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recruit")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class RecruitController {

    private final RecruitService recruitService;

    /**
     * 로그인
     * 이름 + 휴대폰번호
     */
    @PostMapping("/login")
    public ResponseEntity<Recruit> login(@RequestBody Recruit recruit) {

        Recruit result = recruitService.login(
                recruit.getName(),
                recruit.getPhone());

        return ResponseEntity.ok(result);
    }

    /**
     * 지원서 조회
     */
    @GetMapping("/{seq}")
    public ResponseEntity<RecruitResponse> getApplication(
            @PathVariable("seq") Long seq){

        return ResponseEntity.ok(
                recruitService.getApplication(seq)
        );
    }

    /**
     * 지원서 저장
     */
    @PutMapping("/{seq}")
    public ResponseEntity<String> saveApplication(
            @PathVariable("seq") Long seq,
            @RequestBody RecruitSaveRequest request) {

    	request.getRecruit().setSeq(seq);

    	recruitService.saveApplication(request);

        return ResponseEntity.ok("저장되었습니다.");
    }

    /**
     * 지원서 제출
     */
    @PatchMapping("/{seq}/submit")
    public ResponseEntity<String> submitApplication(@PathVariable("seq") Long seq)
    {
        recruitService.submit(seq);

        return ResponseEntity.ok("제출되었습니다.");
    }    
}