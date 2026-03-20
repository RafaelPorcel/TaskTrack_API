package com.example.tasktrack_api.repository;

import com.example.tasktrack_api.model.Task;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Clase encargada de HABLAR CON BBDD -> buscar, crear, borrar...
@Repository // Indica a Spring Boot que es la clase encargada de los datos
public class TaskRepository {

    private List<Task> tasks = new ArrayList<>();// Lista para guardas las tareas
    private Long idCounter = 1L;

    public List<Task> findAll() {
        return tasks;
    }

    // Método para buscar tareas mediante id
    public Optional<Task> findById (Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    // Método para guardar tareas
    public Task save(Task task) { // Le pasamos por atributo una tarea de tipo Task
        task.setId(idCounter);// A la tarea le asignamos su id mediante el idCounter que iniciamos en 1
        idCounter++;// idCounter lo incrementamos en 1
        tasks.add(task);// Se guarda la tarea en la lista
        return task;// Nos retorna la tarea con su id ya asignado
    }

}
