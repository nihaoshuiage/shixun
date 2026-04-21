package com.campus.oa.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "homework_submission")
public class HomeworkSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "homework_id", nullable = false)
    private Homework homework;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    private String filePath;
    
    private String fileName;
    
    private Long fileSize;
    
    private String fileType;
    
    private Integer score;
    
    private String comment;
    
    private Integer status;
    
    private LocalDateTime submitTime;
    
    private LocalDateTime reviewTime;
    
    @ManyToOne
    @JoinColumn(name = "reviewer_id")
    private User reviewer;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
