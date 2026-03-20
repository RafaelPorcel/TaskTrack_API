package com.example.tasktrack_api.service;

import com.example.tasktrack_api.dto.TaskRequestDTO;
import com.example.tasktrack_api.model.Task;
import com.example.tasktrack_api.model.TaskStatus;
import com.example.tasktrack_api.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Clase donde va la LÓGICA de negocio
@Service // Le indica a Spring Boot que es una clase de Servicio
@RequiredArgsConstructor// Para crear el constructor
public class TaskService {

    // Declaramos el repositorio para que el servicio pueda usarlo
    private final TaskRepository taskRepository;

    /**** MÉTODOS QUE LLAMAN AL REPOSITORIO ****/

    public List<Task> getAllTask() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // Aquí creo una tarea con todos los atributos y la retorno al TaskRepository donde se añade a la lista y se guarda
    // Recibe los parametros que puede meter el cliente y le añado el status solo, los demás se le añaden en el repository
    public Task createTask (TaskRequestDTO taskDto) {
        // Creo una nueva tarea con todos los atributos, no la DTO
        Task newTask = new Task();
        // Le paso el valor de los atributos del DTO a la nueva tarea creada antes
        newTask.setTitle(taskDto.getTitle());
        newTask.setDescription(taskDto.getDescription());
        newTask.setAssignedTo(taskDto.getAssignedTo());
        // Le añado lógica de negocio, como es una tarea nueva empieza como PENDING
        newTask.setStatus(TaskStatus.PENDING);
        // Retorno la tarea pasándosela al método que tengo en el paquete repository y le añado allí los otros dos valores
        return taskRepository.save(newTask);
    }



}
