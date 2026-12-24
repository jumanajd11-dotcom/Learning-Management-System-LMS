package com.example.Lab7.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {

    @NotEmpty(message = "id must be not empty")
    private String id;

    @NotEmpty(message = "name must be not empty")
    private String name;

    @NotEmpty(message = "type must be not empty")
    @Pattern(regexp = "online|onsite", message = "type must be online or onsite")
    private String type;

    @Positive(message = "price must be more than 0")
    private double price;

    @Positive(message = "capacity must be more than 0")
    private int capacity;

    @NotNull(message = "start date must be not empty")
    private LocalDate startDate;

    @NotNull(message = "end date must be not empty")
    private LocalDate endDate;
}