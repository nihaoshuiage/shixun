package com.campus.oa.repository;

import com.campus.oa.entity.ClassroomReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ClassroomReservationRepository extends JpaRepository<ClassroomReservation, Long> {
    List<ClassroomReservation> findByUserId(Long userId);
    List<ClassroomReservation> findByApproverId(Long approverId);
    List<ClassroomReservation> findByStatus(Integer status);
    List<ClassroomReservation> findByClassroomName(String classroomName);
    List<ClassroomReservation> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
}
