package com.campus.oa.repository;

import com.campus.oa.entity.InternshipMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipMaterialRepository extends JpaRepository<InternshipMaterial, Long> {
    List<InternshipMaterial> findByStudentId(Long studentId);
    List<InternshipMaterial> findByReviewerId(Long reviewerId);
    List<InternshipMaterial> findByStatus(Integer status);
    List<InternshipMaterial> findByMaterialType(String materialType);
}
