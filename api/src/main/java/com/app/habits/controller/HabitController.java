package com.app.habits.controller;

import com.app.habits.model.CompletionRequest;
import com.app.habits.model.CreateHabitRequest;
import com.app.habits.model.HabitCompletionResponse;
import com.app.habits.model.HabitResponse;
import com.app.habits.service.HabitService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/habits")
public class HabitController {

    @Autowired
    private HabitService habitService;

    @PostMapping("/add")
    public ResponseEntity<HabitResponse> addHabit(@RequestBody @Valid CreateHabitRequest request) {
        HabitResponse created = habitService.registerHabit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/")
    public List<HabitResponse> listHabits() {
        return habitService.listHabits();
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> removeHabit(@PathVariable Long id) {
        habitService.removeHabitById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/completions")
    public ResponseEntity<HabitCompletionResponse> updateHabitCompletion(
            @PathVariable Long id,
            @RequestBody @Valid CompletionRequest request) {
        HabitCompletionResponse completion = habitService.registerCompletion(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(completion);
    }

    @DeleteMapping("/{id}/completions/{date}")
    public ResponseEntity<Void> removeHabitCompletion(
            @PathVariable Long id,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        habitService.removeCompletion(id, date);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/completions")
    public List<HabitCompletionResponse> listHabitCompletion(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return habitService.listCompletions(id, from, to);
    }
}
