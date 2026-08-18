package com.example.demo.mapper;

import com.example.demo.entity.Certificate;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CertificateMapper {

    List<Certificate> findByRecruitSeq(Long seq);

    void insertCertificate(Certificate certificate);

    void updateCertificate(Certificate certificate);

    void deleteCertificate(Long certSeq);
    
    void deleteByRecruitSeq(Long seq);
}