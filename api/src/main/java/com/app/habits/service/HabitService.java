package com.app.habits.service;

import com.app.habits.exception.HabitCompletionNotFoundException;
import com.app.habits.exception.HabitNotFoundException;
import com.app.habits.model.CompletionRequest;
import com.app.habits.model.CreateHabitRequest;
import com.app.habits.model.HabitCompletionResponse;
import com.app.habits.model.HabitResponse;
import com.app.habits.model.entity.Habit;
import com.app.habits.model.entity.HabitCompletion;
import com.app.habits.repository.HabitCompletionRepository;
import com.app.habits.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HabitService {

    @Autowired
    HabitRepository habitRepository;

    @Autowired
    HabitCompletionRepository habitCompletionRepository;

    public HabitResponse registerHabit(CreateHabitRequest request) {
        Habit item = new Habit();
        item.setName(request.name());
        item.setDescription(request.description());
        Habit saved = habitRepository.save(item);
        return toResponse(saved);
    }

    public List<HabitResponse> listHabits() {
        return habitRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public void removeHabitById(Long id) {
        Habit habit = findHabitOrThrow(id);
        habitRepository.delete(habit);
    }

    public HabitCompletionResponse registerCompletion(Long habitId, CompletionRequest request) {
        findHabitOrThrow(habitId);
        return habitCompletionRepository.findByHabitIdAndCompletionDate(habitId, request.date())
                .map(this::toResponse)
                .orElseGet(() -> {
                    HabitCompletion completion = new HabitCompletion();
                    completion.setHabitId(habitId);
                    completion.setCompletionDate(request.date());
                    return toResponse(habitCompletionRepository.save(completion));
                });
    }

    public void removeCompletion(Long habitId, LocalDate date) {
        findHabitOrThrow(habitId);
        HabitCompletion completion = habitCompletionRepository
                .findByHabitIdAndCompletionDate(habitId, date)
                .orElseThrow(() -> new HabitCompletionNotFoundException(habitId, date));
        habitCompletionRepository.delete(completion);
    }

    public List<HabitCompletionResponse> listCompletions(Long habitId, LocalDate from, LocalDate to) {
        findHabitOrThrow(habitId);
        return habitCompletionRepository.findByHabitIdAndCompletionDateBetween(habitId, from, to).stream()
                .map(this::toResponse)
                .toList();
    }

    // Helper

    private Habit findHabitOrThrow(Long id) {
        return habitRepository.findById(id).orElseThrow(() -> new HabitNotFoundException(id));
    }

    // Mappers
    private HabitResponse toResponse(Habit habit) {
        return new HabitResponse(habit.getId(), habit.getName(), habit.getDescription(), habit.getCreatedAt());
    }

    private HabitCompletionResponse toResponse(HabitCompletion completion) {
        return new HabitCompletionResponse(completion.getId(), completion.getHabitId(), completion.getCompletionDate());
    }
}
