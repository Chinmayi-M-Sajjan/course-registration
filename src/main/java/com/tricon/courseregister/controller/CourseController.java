package com.tricon.courseregister.controller;

import com.tricon.courseregister.dto.CourseDto;
import com.tricon.courseregister.entity.Course;
import com.tricon.courseregister.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {
    private final CourseService service;

    @PostMapping
    public ResponseEntity<CourseDto> create(@Valid @RequestBody CourseDto dto){
        Course c = Course.builder().title(dto.getTitle()).description(dto.getDescription()).build();
        Course saved = service.create(c);
        CourseDto resp = new CourseDto(saved.getId(), saved.getTitle(), saved.getDescription());
        return ResponseEntity.created(URI.create("/api/courses/" + saved.getId())).body(resp);
    }

    @GetMapping("/{id}")
    public CourseDto get(@PathVariable Long id){
        Course c = service.getById(id);
        return new CourseDto(c.getId(), c.getTitle(), c.getDescription());
    }

    @GetMapping
    public List<CourseDto> list(){
        return service.list().stream()
                .map(c -> new CourseDto(c.getId(), c.getTitle(), c.getDescription()))
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public CourseDto update(@PathVariable Long id, @Valid @RequestBody CourseDto dto){
        Course upd = Course.builder().title(dto.getTitle()).description(dto.getDescription()).build();
        Course saved = service.update(id, upd);
        return new CourseDto(saved.getId(), saved.getTitle(), saved.getDescription());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
