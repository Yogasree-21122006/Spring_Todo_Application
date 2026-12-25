package com.example.todo.service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;

@Service
public class TodoServiceImp implements TodoService {

    private final TodoRepository todoRepository;

    public TodoServiceImp(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request) {

        TodoModel todo = new TodoModel();

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());

        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodos() {
        return todoRepository.findAll();
    }

    @Override
    @Cacheable(cacheNames = "TodobyId", key = "#p0")
    public TodoModel getTodoById(Long id) {

        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    @Override
    @CachePut(cacheNames = "TodobyId", key = "#p0")
    public TodoModel updateTodoById(Long id, TodoRequest request) {

        TodoModel todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());

        // flush pannina dhaan cache-ku pudhu updatedAt pogum
        return todoRepository.saveAndFlush(todo);
    }

    @Override
    @CacheEvict(cacheNames = "TodobyId", key = "#p0")
    public void deleteTodoById(Long id) {

        TodoModel todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todoRepository.delete(todo);
    }

    @Override
    public Page<TodoModel> pagination(Pageable pageable) {
        return todoRepository.findAll(pageable);
    }
}