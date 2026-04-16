package com.example.demo.controller;

import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("api")
public class TodoController {
    @Autowired
    private TodoService todoService;
@PostMapping("/create")
ResponseEntity<Todo> createUser( @Valid @RequestBody Todo todo){
    return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
}
@ApiResponses(value={@ApiResponse(responseCode = "200",description = "todo retrieved"),@ApiResponse(responseCode = "404",description = "todo not found")})
@GetMapping("/{id}")
    ResponseEntity<Todo> getByReferenceId(@PathVariable String id){
    try {
        Todo createTodo = todoService.getTodoById(id);

        return new ResponseEntity<>(createTodo, HttpStatus.OK);
    }catch(RuntimeException exception){
        log.info("");
        log.error("",exception);
        log.warn("");

         return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);

    }}
    @GetMapping
    ResponseEntity<List<Todo>> getAllTodos(){
        return new ResponseEntity<List<Todo>>(todoService.getTodos(),HttpStatus.OK);
    }
    @PutMapping
    ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo ){
    return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);

    }
    @DeleteMapping("/{id}")
    void deletetodo(@PathVariable String id){
    todoService.deleteById(id);
    }
    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getpages(@RequestParam int pages,@RequestParam int size){
    return new ResponseEntity<>(todoService.getAllTodoPages(pages,size),HttpStatus.OK);

    }
}
