package com.campus.oa.repository;

import com.campus.oa.entity.ResearchProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResearchProjectRepository extends JpaRepository<ResearchProject, Long> {
    List<ResearchProject> findByPrincipalId(Long principalId);
    List<ResearchProject> findByDepartmentId(Long departmentId);
    List<ResearchProject> findByProjectType(String projectType);
    List<ResearchProject> findByLevel(String level);
    List<ResearchProject> findByStatus(Integer status);
}
