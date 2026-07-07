package com.app.habits.model;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CompletionRequest(
        @NotNull LocalDate date
) {}

