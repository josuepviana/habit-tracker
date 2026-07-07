package com.app.habits.exception;

import java.time.LocalDate;

public class HabitCompletionNotFoundException extends RuntimeException {
    public HabitCompletionNotFoundException(Long habitId, LocalDate date) {
        super("Conclusão não encontrada para o hábito " + habitId + " na data " + date);
    }
}
