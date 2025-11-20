package com.tricon.courseregister.controller;

import com.tricon.courseregister.dto.EnrollmentDto;
import com.tricon.courseregister.entity.Enrollment;
import com.tricon.courseregister.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@Slf4j
public class EnrollmentController {
    private final EnrollmentService service;

    @PostMapping
    public ResponseEntity<EnrollmentDto> enroll(@Valid @RequestBody EnrollmentDto dto){
        Enrollment e = service.enroll(dto.getStudentId(), dto.getCourseId());
        EnrollmentDto resp = new EnrollmentDto(e.getId(), e.getStudent().getId(), e.getCourse().getId(), e.getEnrolledAt());
        return ResponseEntity.created(URI.create("/api/enrollments/" + e.getId())).body(resp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> withdraw(@PathVariable Long id){
        service.withdraw(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/student/{studentId}")
    public List<EnrollmentDto> listByStudent(@PathVariable Long studentId){
        return service.listByStudent(studentId).stream()
                .map(e -> new EnrollmentDto(e.getId(), e.getStudent().getId(), e.getCourse().getId(), e.getEnrolledAt()))
                .collect(Collectors.toList());
    }

    @GetMapping("/course/{courseId}")
    public List<EnrollmentDto> listByCourse(@PathVariable Long courseId){
        return service.listByCourse(courseId).stream()
                .map(e -> new EnrollmentDto(e.getId(), e.getStudent().getId(), e.getCourse().getId(), e.getEnrolledAt()))
                .collect(Collectors.toList());
    }
}
