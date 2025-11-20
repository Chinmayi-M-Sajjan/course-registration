package com.tricon.courseregister.service;

import com.tricon.courseregister.entity.Course;
import com.tricon.courseregister.exception.ResourceNotFoundException;
import com.tricon.courseregister.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseService {
    private final CourseRepository courseRepository;

    public Course create(Course course){
        log.info("Creating course:", course.getTitle());
        return courseRepository.save(course);
    }
    public Course getById(Long id){
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + id));
    }
    public List<Course> list(){
        return courseRepository.findAll();
    }
    public Course update(Long id, Course updated){
        Course c = getById(id);
        c.setTitle(updated.getTitle());
        c.setDescription(updated.getDescription());
        return courseRepository.save(c);
    }
    public void delete(Long id){
        Course c = getById(id);
        courseRepository.delete(c);
    }
}
