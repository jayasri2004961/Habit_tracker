
package com.example.habittracker.dao;

import com.example.habittracker.entity.Habit;

import java.util.List;

public interface HabitDao {

    void save(Habit habit);

    void update(Habit habit);

    void delete(Habit habit);

    Habit findById(Long id);

    List<Habit> findAll();
}
