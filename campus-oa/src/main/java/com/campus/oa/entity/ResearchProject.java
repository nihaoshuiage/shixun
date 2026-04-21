package com.campus.oa.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "research_project")
public class ResearchProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String projectName;
    
    private String projectCode;
    
    private String projectType;
    
    private String level;
    
    private Double budget;
    
    private LocalDateTime startDate;
    
    private LocalDateTime endDate;
    
    private Integer status;
    
    @ManyToOne
    @JoinColumn(name = "principal_id", nullable = false)
    private User principal;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    
    private String description;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
