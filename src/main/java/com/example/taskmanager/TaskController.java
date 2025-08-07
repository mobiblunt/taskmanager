package com.example.taskmanager;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/tasks") // We'll change the base path
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping
    public ModelAndView getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        ModelAndView mav = new ModelAndView("tasks"); // The name of our view file
        mav.addObject("tasks", tasks); // Add the list of tasks to the model
        return mav;
    }

    // The other API methods like POST, PUT, DELETE can stay as they are,
    // or you can create new methods to handle forms for a full MVC approach.

    @PostMapping("/add")
    public String addTask(@RequestParam String description) {
    taskRepository.save(new Task(description));
    return "redirect:/tasks";
}

// Method to show the edit form
@GetMapping("/edit/{id}")
public ModelAndView showEditForm(@PathVariable Long id) {
    Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
    ModelAndView mav = new ModelAndView("edit-task");
    mav.addObject("task", task);
    return mav;
}

// Method to handle the form submission for updating a task
@PostMapping("/update/{id}")
public String updateTask(@PathVariable Long id, @ModelAttribute Task task) {
    taskRepository.save(task); // The `save` method handles both create and update
    return "redirect:/tasks";
}

@GetMapping("/delete/{id}")
public String deleteTask(@PathVariable Long id) {
    taskRepository.deleteById(id);
    return "redirect:/tasks";
}
}