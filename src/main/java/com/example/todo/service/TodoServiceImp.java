package com.example.todo.service;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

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
        todo.setCompleted(request.completed()!=null && request.completed());
        return todoRepository.save(todo);
    }
    @Override
    public List<TodoModel> getAllTodos() {
        return todoRepository.findAll();
    }
    @Override
    public TodoModel getTodoById(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
    }
    @Override
    public TodoModel updateTodoById(Long id, TodoRequest request) {
        TodoModel todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed()!=null && request.completed());
        return todoRepository.save(todo);
    }
    @Override
    public void deleteTodoById(Long id) {
        TodoModel todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
        todoRepository.delete(todo);
    }
    

}
