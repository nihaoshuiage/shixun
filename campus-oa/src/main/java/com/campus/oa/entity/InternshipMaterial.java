package com.campus.oa.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "internship_material")
public class InternshipMaterial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    private String materialType;
    
    private String title;
    
    private String filePath;
    
    private String fileName;
    
    private Long fileSize;
    
    private String fileType;
    
    private Integer status;
    
    private String remark;
    
    @ManyToOne
    @JoinColumn(name = "reviewer_id")
    private User reviewer;
    
    private LocalDateTime reviewTime;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
