package com.app.todoapp.controller;


import com.app.todoapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @RequestMapping("/tasks")
    public String getTasks(Model model){
        List<String> tasks=taskService.getAllTask();
        model.addAttribute("tasks",tasks);
        return "tasks"; //retun view
    }
}
