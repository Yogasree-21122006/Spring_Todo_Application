package com.example.todo.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.PageRequest;

import com.example.todo.service.TodoService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController //post,put,delete,get
@RequestMapping("/api/todo")

public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@RequestBody TodoRequest request) {
        TodoModel todo = todoService.postTodo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    @GetMapping("/getalltodos")
    public ResponseEntity<List<TodoModel>> getAllTodos() {
        List<TodoModel> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }
    @GetMapping("/gettodo/{id}")
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
        TodoModel todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }
    @PostMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodoById(@PathVariable Long id, @RequestBody TodoRequest request) {
        TodoModel updatedTodo = todoService.updateTodoById(id, request);
        return ResponseEntity.ok(updatedTodo);
    }
    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodoById(@PathVariable Long id) {
        todoService.deleteTodoById(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/pagination")
    public ResponseEntity<Page<TodoModel>> pagination(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TodoModel> todoPage = todoService.pagination(pageable);
        return ResponseEntity.ok(todoPage);
    }
    @GetMapping("/page")
    public ResponseEntity<Page<TodoModel>> pagination(@PageableDefault(page=0,size=5,sort="id",direction=Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(todoService.pagination(pageable));
    }
    



}
