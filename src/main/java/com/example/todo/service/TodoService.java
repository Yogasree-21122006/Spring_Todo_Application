package com.example.todo.service;
import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import java.util.List;
public interface TodoService {
    //create a new todo
    TodoModel postTodo(TodoRequest request);
    //read all todos
    List<TodoModel> getAllTodos();
    //read a todo by id
    TodoModel getTodoById(Long id);
    //update a todo by id
    TodoModel updateTodoById(Long id, TodoRequest request);
    //delete a todo by id
    void deleteTodoById(Long id);

}
