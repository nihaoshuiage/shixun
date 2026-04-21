package com.campus.oa.repository;

import com.campus.oa.entity.HomeworkSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomeworkSubmissionRepository extends JpaRepository<HomeworkSubmission, Long> {
    List<HomeworkSubmission> findByHomeworkId(Long homeworkId);
    List<HomeworkSubmission> findByStudentId(Long studentId);
    List<HomeworkSubmission> findByReviewerId(Long reviewerId);
    List<HomeworkSubmission> findByStatus(Integer status);
}
