package com.tricon.courseregister.controller;

import com.tricon.courseregister.dto.StudentDto;
import com.tricon.courseregister.entity.Student;
import com.tricon.courseregister.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {
    private final StudentService service;

    @PostMapping
    public ResponseEntity<StudentDto> create(@Valid @RequestBody StudentDto dto){
        Student s = Student.builder().name(dto.getName()).email(dto.getEmail()).phone(dto.getPhone()).build();
        Student saved = service.create(s);
        StudentDto resp = new StudentDto(saved.getId(), saved.getName(), saved.getEmail(), saved.getPhone());
        return ResponseEntity.created(URI.create("/api/students/" + saved.getId())).body(resp);
    }

    @GetMapping("/{id}")
    public StudentDto get(@PathVariable Long id){
        Student s = service.getById(id);
        return new StudentDto(s.getId(), s.getName(), s.getEmail(), s.getPhone());
    }

    @GetMapping
    public List<StudentDto> list(){
        return service.list().stream()
                .map(s -> new StudentDto(s.getId(), s.getName(), s.getEmail(), s.getPhone()))
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public StudentDto update(@PathVariable Long id, @Valid @RequestBody StudentDto dto){
        Student upd = Student.builder().name(dto.getName()).email(dto.getEmail()).phone(dto.getPhone()).build();
        Student saved = service.update(id, upd);
        return new StudentDto(saved.getId(), saved.getName(), saved.getEmail(), saved.getPhone());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
