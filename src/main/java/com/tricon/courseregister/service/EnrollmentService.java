package com.tricon.courseregister.service;

import com.tricon.courseregister.entity.Course;
import com.tricon.courseregister.entity.Enrollment;
import com.tricon.courseregister.entity.Student;
import com.tricon.courseregister.exception.ResourceNotFoundException;
import com.tricon.courseregister.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public Enrollment enroll(Long studentId, Long courseId){
        Student student = studentService.getById(studentId);
        Course course = courseService.getById(courseId);

        enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .ifPresent(e -> { throw new IllegalArgumentException("Student already enrolled"); });

        Enrollment e = Enrollment.builder()
                .student(student)
                .course(course)
                .enrolledAt(LocalDate.now())
                .build();

        log.info("Enrolling student into course", studentId, courseId);
        return enrollmentRepository.save(e);
    }

    public void withdraw(Long enrollmentId){
        Enrollment e = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + enrollmentId));
        enrollmentRepository.delete(e);
    }

    public List<Enrollment> listByStudent(Long studentId){
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> listByCourse(Long courseId){
        return enrollmentRepository.findByCourseId(courseId);
    }
}
