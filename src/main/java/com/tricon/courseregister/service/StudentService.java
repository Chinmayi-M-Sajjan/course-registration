package com.tricon.courseregister.service;

import com.tricon.courseregister.entity.Student;
import com.tricon.courseregister.exception.ResourceNotFoundException;
import com.tricon.courseregister.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {
    private final StudentRepository studentRepository;

    public Student create(Student s){
        log.info("Creating student:", s.getEmail());
        return studentRepository.save(s);
    }

    public Student getById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    public List<Student> list()
    {
        return studentRepository.findAll();
    }

    public Student update(Long id, Student updated){
        Student s = getById(id);
        s.setName(updated.getName());
        s.setEmail(updated.getEmail());
        s.setPhone(updated.getPhone());
        return studentRepository.save(s);
    }

    public void delete(Long id){
        Student s = getById(id);
        studentRepository.delete(s);
    }
}
