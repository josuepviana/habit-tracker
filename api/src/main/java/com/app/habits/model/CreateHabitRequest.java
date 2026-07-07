package com.app.habits.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateHabitRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 2000) String description
) {}