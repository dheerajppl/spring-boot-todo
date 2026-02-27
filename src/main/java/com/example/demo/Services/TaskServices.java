package com.example.demo.Services;

import com.example.demo.models.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServices {
    private final TaskRepository taskRepository;

    public TaskServices(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task>getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id){
        return  taskRepository.findById(id).orElse(null);
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updateTask){
        Task task = taskRepository.findById(id).orElseThrow();
        task.setTitle(updateTask.getTitle());
        task.setCompleted(updateTask.isCompleted());
        return  taskRepository.save(task);
    }

    public  void deletetask(Long id){
        taskRepository.deleteById(id);
    }


}
