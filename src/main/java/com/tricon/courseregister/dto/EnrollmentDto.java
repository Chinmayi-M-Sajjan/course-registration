package com.tricon.courseregister.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDto {

    private Long id;

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;

    private LocalDate enrolledAt;
}
