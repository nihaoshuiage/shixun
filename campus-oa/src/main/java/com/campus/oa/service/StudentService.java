package com.campus.oa.service;

import com.campus.oa.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student save(Student student);
    Student update(Student student);
    void delete(Long id);
    Optional<Student> findById(Long id);
    Optional<Student> findByStudentId(String studentId);
    List<Student> findAll();
    List<Student> findByDepartmentId(Long departmentId);
    List<Student> findByClassTeacherId(Long classTeacherId);
    List<Student> findByClassName(String className);
}
