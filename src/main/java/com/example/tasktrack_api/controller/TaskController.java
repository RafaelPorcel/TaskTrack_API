package com.example.tasktrack_api.controller;

import com.example.tasktrack_api.dto.TaskRequestDTO;
import com.example.tasktrack_api.model.Task;
import com.example.tasktrack_api.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    // Declaro una variable de la clase del Service para poder traerlo en los métodos
    private final TaskService taskService;

    // Endpoint para obtener todas las tareas
    @GetMapping
    public ResponseEntity<List<Task>> getAllTask() {
        // Creo lista de Task con el metodo de getAllTask de la clase del Service,
        List<Task> tasks = taskService.getAllTask();
        // Retorno todas las tareas dentro del ResponseEntity para controlar la respuesta
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<?> createTask (@RequestBody TaskRequestDTO task) {
        // Creo una nueva tarea y se lo paso al Service, pero le paso una tarea DTO desde el cliente
        Task newTask = taskService.createTask(task);
        // Retorno un estado http y en el body la nueva tarea
        return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
    }

}
