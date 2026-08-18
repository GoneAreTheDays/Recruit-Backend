package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.RecruitResponse;
import com.example.demo.dto.RecruitSaveRequest;
import com.example.demo.entity.Career;
import com.example.demo.entity.Certificate;
import com.example.demo.entity.Education;
import com.example.demo.entity.Recruit;
import com.example.demo.mapper.CareerMapper;
import com.example.demo.mapper.CertificateMapper;
import com.example.demo.mapper.EducationMapper;
import com.example.demo.mapper.RecruitMapper;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
@Transactional
public class RecruitServiceImpl implements RecruitService {

    private final RecruitMapper recruitMapper;
    private final EducationMapper educationMapper;
    private final CareerMapper careerMapper;
    private final CertificateMapper certificateMapper;

    /**
     * 로그인
     * 이름 + 휴대폰번호 조회
     * 없으면 신규 생성
     */
    @Override
    public Recruit login(String name, String phone) {

        Recruit recruit = recruitMapper.login(name, phone);

        if (recruit == null) {

            recruit = Recruit.builder()
                    .name(name)
                    .phone(phone)
                    .submit(0)
                    .build();

            recruitMapper.insertRecruit(recruit);
        }

        return recruit;
    }

    /**
     * 지원서 조회
     */
    @Override
    @Transactional(readOnly = true)
    public RecruitResponse getApplication(Long seq) {

        Recruit recruit = recruitMapper.findBySeq(seq);

        if (recruit == null) {
            throw new RuntimeException("지원자 정보를 찾을 수 없습니다.");
        }

        List<Education> educations = educationMapper.findByRecruitSeq(seq);

        List<Career> careers = careerMapper.findByRecruitSeq(seq);

        List<Certificate> certificates = certificateMapper.findByRecruitSeq(seq);

        return RecruitResponse.builder()
                .recruit(recruit)
                .educations(educations)
                .careers(careers)
                .certificates(certificates)
                .build();
    }

    /**
     * 지원서 저장
     */
    @Override
    @Transactional
    public void saveApplication(RecruitSaveRequest request) {

        Recruit recruit = request.getRecruit();

        // 개인정보 저장
        recruitMapper.updateRecruit(recruit);

        Long seq = recruit.getSeq();

        // ============================
        // 기존 데이터 삭제
        // ============================

        educationMapper.deleteByRecruitSeq(seq);

        careerMapper.deleteByRecruitSeq(seq);

        certificateMapper.deleteByRecruitSeq(seq);

        // ============================
        // 학력 저장
        // ============================

        if (request.getEducations() != null) {

            for (Education education : request.getEducations()) {

                education.setSeq(seq);

                educationMapper.insertEducation(education);
            }
        }

        // ============================
        // 경력 저장
        // ============================

        if (request.getCareers() != null) {

            for (Career career : request.getCareers()) {

                career.setSeq(seq);

                careerMapper.insertCareer(career);
            }
        }

        // ============================
        // 자격증 저장
        // ============================

        if (request.getCertificates() != null) {

            for (Certificate certificate : request.getCertificates()) {

                certificate.setSeq(seq);

                certificateMapper.insertCertificate(certificate);
            }
        }
    }

    
    /**
     * 제출
     */
    @Override
    @Transactional
    public void submit(Long seq) {
    	
    	Recruit recruit = recruitMapper.findBySeq(seq);

        if(recruit.getSubmit() == 1){
            throw new RuntimeException("이미 제출된 지원서입니다.");
        }
        
        recruitMapper.submit(seq);
    }    
}