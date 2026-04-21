package com.campus.oa.service;

import com.campus.oa.entity.InternshipMaterial;

import java.util.List;
import java.util.Optional;

public interface InternshipMaterialService {
    InternshipMaterial save(InternshipMaterial material);
    InternshipMaterial update(InternshipMaterial material);
    void delete(Long id);
    Optional<InternshipMaterial> findById(Long id);
    List<InternshipMaterial> findAll();
    List<InternshipMaterial> findByStudentId(Long studentId);
    List<InternshipMaterial> findByReviewerId(Long reviewerId);
    List<InternshipMaterial> findByStatus(Integer status);
    List<InternshipMaterial> findByMaterialType(String materialType);
}
