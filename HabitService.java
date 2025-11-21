
package com.example.habittracker.service;

import com.example.habittracker.entity.Habit;

import java.util.List;

public interface HabitService {

    void createHabit(Habit habit);

    void updateHabit(Habit habit);

    void deleteHabit(Long id);

    Habit getHabitById(Long id);

    List<Habit> getAllHabits();
}
