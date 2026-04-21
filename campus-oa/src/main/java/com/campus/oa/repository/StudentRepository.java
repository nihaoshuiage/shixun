package com.campus.oa.repository;

import com.campus.oa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByStudentId(String studentId);
    List<Student> findByDepartmentId(Long departmentId);
    List<Student> findByClassTeacherId(Long classTeacherId);
    List<Student> findByClassName(String className);
}
