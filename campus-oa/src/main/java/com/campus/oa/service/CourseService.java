package com.campus.oa.service;

import com.campus.oa.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    Course save(Course course);
    Course update(Course course);
    void delete(Long id);
    Optional<Course> findById(Long id);
    List<Course> findAll();
    List<Course> findByTeacherId(Long teacherId);
    List<Course> findByDepartmentId(Long departmentId);
    List<Course> findBySemester(String semester);
    List<Course> findByGrade(String grade);
}
