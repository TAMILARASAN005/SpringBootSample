package com.example.demo.service;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
 @Autowired
    private TodoRepository todoRepository;
 public Todo createTodo(Todo todo) {
     return todoRepository.save(todo);
 }
     public Todo getTodoById(String id){
     return todoRepository.findById(id).orElseThrow(() ->new RuntimeException("Todo not Found"));


 }
 public List<Todo> getTodos(){
     return todoRepository.findAll();
 }
 public Todo updateTodo(Todo todo){
     return todoRepository.save(todo);
 }
 public void deleteById(String id){
     todoRepository.delete(getTodoById(id));
 }
 public void deleteTodo(Todo todo){
     todoRepository.delete(todo);
 }
 public Page<Todo> getAllTodoPages(int pages,int size){
     Pageable pageable = PageRequest.of(pages,size);
     return  todoRepository.findAll(pageable);
 }
}
