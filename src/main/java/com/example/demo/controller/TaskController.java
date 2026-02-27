package com.example.demo.controller;

import com.example.demo.Services.TaskServices;
import com.example.demo.models.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskServices taskServices;

    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }

    @GetMapping
    public  List<Task> getAllTasks(){
        return  taskServices.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskByid(@PathVariable Long id){
        return taskServices.getTaskById(id);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        return taskServices.createTask(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task){
        return  taskServices.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        taskServices.deletetask(id);
        return "Task deleted successfully";
    }
}
