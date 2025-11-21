
package com.example.habittracker;

import com.example.habittracker.entity.Habit;
import com.example.habittracker.service.HabitService;
import com.example.habittracker.service.HabitServiceImpl;
import com.example.habittracker.util.HibernateUtil;

import java.util.List;

public class App {

    public static void main(String[] args) {
        HabitService habitService = new HabitServiceImpl();

        System.out.println("Creating habits...");
        Habit habit1 = new Habit("Exercise", "Daily morning exercise", false);
        habitService.createHabit(habit1);

        Habit habit2 = new Habit("Read", "Read a book for 30 minutes", false);
        habitService.createHabit(habit2);

        System.out.println("Listing all habits:");
        List<Habit> habits = habitService.getAllHabits();
        for (Habit h : habits) {
            System.out.println(h.getId() + ": " + h.getName() + " - Completed: " + h.isCompleted());
        }

        System.out.println("Updating habit completion status...");
        habit1.setCompleted(true);
        habitService.updateHabit(habit1);

        System.out.println("Habit after update:");
        Habit updatedHabit = habitService.getHabitById(habit1.getId());
        System.out.println(updatedHabit.getId() + ": " + updatedHabit.getName() + " - Completed: " + updatedHabit.isCompleted());

        System.out.println("Deleting a habit...");
        habitService.deleteHabit(habit2.getId());

        System.out.println("Listing all habits after deletion:");
        habits = habitService.getAllHabits();
        for (Habit h : habits) {
            System.out.println(h.getId() + ": " + h.getName() + " - Completed: " + h.isCompleted());
        }

        HibernateUtil.shutdown();
    }
}
