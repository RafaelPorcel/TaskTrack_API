package com.example.tasktrack_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Clase que representa el 'molde' de lo que el cliente enviara para crear o actualizar datos (sin ID, sin status...)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaskRequestDTO {

    private String title;
    private String description;
    private String assignedTo;

}
