package com.campus.oa.service.impl;

import com.campus.oa.entity.InternshipMaterial;
import com.campus.oa.repository.InternshipMaterialRepository;
import com.campus.oa.service.InternshipMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InternshipMaterialServiceImpl implements InternshipMaterialService {

    @Autowired
    private InternshipMaterialRepository internshipMaterialRepository;

    @Override
    public InternshipMaterial save(InternshipMaterial material) {
        material.setCreateTime(LocalDateTime.now());
        material.setUpdateTime(LocalDateTime.now());
        return internshipMaterialRepository.save(material);
    }

    @Override
    public InternshipMaterial update(InternshipMaterial material) {
        material.setUpdateTime(LocalDateTime.now());
        return internshipMaterialRepository.save(material);
    }

    @Override
    public void delete(Long id) {
        internshipMaterialRepository.deleteById(id);
    }

    @Override
    public Optional<InternshipMaterial> findById(Long id) {
        return internshipMaterialRepository.findById(id);
    }

    @Override
    public List<InternshipMaterial> findAll() {
        return internshipMaterialRepository.findAll();
    }

    @Override
    public List<InternshipMaterial> findByStudentId(Long studentId) {
        return internshipMaterialRepository.findByStudentId(studentId);
    }

    @Override
    public List<InternshipMaterial> findByReviewerId(Long reviewerId) {
        return internshipMaterialRepository.findByReviewerId(reviewerId);
    }

    @Override
    public List<InternshipMaterial> findByStatus(Integer status) {
        return internshipMaterialRepository.findByStatus(status);
    }

    @Override
    public List<InternshipMaterial> findByMaterialType(String materialType) {
        return internshipMaterialRepository.findByMaterialType(materialType);
    }
}
