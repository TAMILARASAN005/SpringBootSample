package com.example.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "todos")
public class Todo {

    @Id
    private String id;
    @NotNull
    @NotBlank
    private String title;

    private Boolean isCompleted;

}