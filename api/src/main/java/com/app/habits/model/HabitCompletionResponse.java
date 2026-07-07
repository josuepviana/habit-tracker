package com.app.habits.model;

import java.time.LocalDate;

public record HabitCompletionResponse(
        Long id,
        Long habitId,
        LocalDate completionDate
) {}
