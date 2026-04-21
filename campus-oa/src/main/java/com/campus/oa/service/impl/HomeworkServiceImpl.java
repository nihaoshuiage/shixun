package com.campus.oa.service.impl;

import com.campus.oa.entity.Homework;
import com.campus.oa.repository.HomeworkRepository;
import com.campus.oa.service.HomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    @Autowired
    private HomeworkRepository homeworkRepository;

    @Override
    public Homework save(Homework homework) {
        homework.setCreateTime(LocalDateTime.now());
        homework.setUpdateTime(LocalDateTime.now());
        return homeworkRepository.save(homework);
    }

    @Override
    public Homework update(Homework homework) {
        homework.setUpdateTime(LocalDateTime.now());
        return homeworkRepository.save(homework);
    }

    @Override
    public void delete(Long id) {
        homeworkRepository.deleteById(id);
    }

    @Override
    public Optional<Homework> findById(Long id) {
        return homeworkRepository.findById(id);
    }

    @Override
    public List<Homework> findAll() {
        return homeworkRepository.findAll();
    }

    @Override
    public List<Homework> findByCourseId(Long courseId) {
        return homeworkRepository.findByCourseId(courseId);
    }

    @Override
    public List<Homework> findByTeacherId(Long teacherId) {
        return homeworkRepository.findByTeacherId(teacherId);
    }

    @Override
    public List<Homework> findByStatus(Integer status) {
        return homeworkRepository.findByStatus(status);
    }
}
