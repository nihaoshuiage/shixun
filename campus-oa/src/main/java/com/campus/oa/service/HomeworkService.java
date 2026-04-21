package com.campus.oa.service;

import com.campus.oa.entity.Homework;

import java.util.List;
import java.util.Optional;

public interface HomeworkService {
    Homework save(Homework homework);
    Homework update(Homework homework);
    void delete(Long id);
    Optional<Homework> findById(Long id);
    List<Homework> findAll();
    List<Homework> findByCourseId(Long courseId);
    List<Homework> findByTeacherId(Long teacherId);
    List<Homework> findByStatus(Integer status);
}
