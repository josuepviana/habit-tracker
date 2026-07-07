package com.app.habits.exception;

public class HabitNotFoundException extends RuntimeException {
    public HabitNotFoundException(Long id) {
      super("Hábito não encontrado: " + id);
    }
}
