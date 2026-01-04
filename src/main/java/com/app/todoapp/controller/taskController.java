package com.app.todoapp.controller;

// 1. FIXED: Changed Logback Model to Spring UI Model
import org.springframework.ui.Model;
import com.app.todoapp.services.TaskService;

// 2. FIXED: Changed Spring Config Task to your specific Model Task
// Assuming your Task class is in .models
import com.app.todoapp.models.Task;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List; // 3. ADDED: Missing List import

@Controller
public class taskController {

    private final TaskService taskService;

    public taskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/") // It's good practice to provide at least a root path
    public String getTasks(Model model){
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks); // This will work now!
        return "tasks";
    }

    @PostMapping("/") // It's good practice to provide at least a root path
    public String createTask(@RequestParam String title){
        taskService.createTask(title);
        return "redirect:/";
    }
    @GetMapping("{id}/delete") // It's good practice to provide at least a root path
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return "redirect:/";
    }
    @GetMapping("{id}/toggle") // It's good practice to provide at least a root path
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id);
        return "redirect:/";
    }

}