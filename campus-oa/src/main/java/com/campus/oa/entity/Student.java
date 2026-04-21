package com.campus.oa.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String studentId;
    
    @Column(nullable = false)
    private String name;
    
    private String gender;
    
    private Integer age;
    
    @Column(unique = true)
    private String phone;
    
    @Column(unique = true)
    private String email;
    
    private String major;
    
    private String className;
    
    private String grade;
    
    private String dormitory;
    
    @ManyToOne
    @JoinColumn(name = "class_teacher_id")
    private User classTeacher;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    
    private Integer status;
    
    private LocalDateTime enrollmentDate;
    
    private LocalDateTime graduationDate;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
