package com.campus.oa.repository;

import com.campus.oa.entity.Homework;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomeworkRepository extends JpaRepository<Homework, Long> {
    List<Homework> findByCourseId(Long courseId);
    List<Homework> findByTeacherId(Long teacherId);
    List<Homework> findByStatus(Integer status);
}
