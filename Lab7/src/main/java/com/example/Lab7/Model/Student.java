package com.example.Lab7.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @NotEmpty(message = "id must be not empty")
    private String id;

    @NotEmpty(message = "name must be not empty")
    private String name;

    @NotEmpty(message = "email must be not empty")
    @Email(message = "email is not valid")
    private String email;

    @PositiveOrZero(message = "attended days can not be negative")
    private int attendedDays;

    @Positive(message = "course days must be more than 0")
    private int courseDays;

    private boolean certified = false;
}