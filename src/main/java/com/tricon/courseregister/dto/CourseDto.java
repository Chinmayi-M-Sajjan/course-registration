package com.tricon.courseregister.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDto {
    private Long id;

    @NotBlank
    @Size(max=100)
    private String title;

    @Size(max=500)
    private String description;
}
