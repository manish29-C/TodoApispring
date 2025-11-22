package com.example.TodoApispring1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {

    private TodoService todoService;

    private TodoService todoservice2;

    private static List<Todo> todolist;
    private static final String TODO_NOT_FOUND = "Todo not found";

    public TodoController(
            @Qualifier("anotherTodoService") TodoService todoService,
             @Qualifier("fakeTodoService") TodoService todoservice2){

        this.todoService=todoService;
        this.todoservice2=todoservice2;
        todolist=new ArrayList<>();
        todolist.add(new Todo(1,false,"Todo 1",1));
        todolist.add(new Todo(2,false,"Todo 2",2));
    }

    @GetMapping
    public ResponseEntity<List<Todo>> getTodos(@RequestParam(required = false) Boolean isCompleted) {
        System.out.println("Incoming query params: " + isCompleted + " " + this.todoservice2.doSomething());
        return ResponseEntity.ok(todolist);
    }


    @PostMapping
    public Todo createTodos(@RequestBody Todo newTodo){
        todolist.add(newTodo);
        return newTodo;
    }

    @GetMapping("/{todoId}")
    public ResponseEntity<?> getTodoById(@PathVariable Long todoId) {
        for (Todo todo : todolist) {
            if (todo.getId() == todoId) {
                return ResponseEntity.ok(todo);
            }
        }
        // HW: Along with 404 status code, try to send a json {message: Todo not found}
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(TODO_NOT_FOUND);
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<?> deleteTodoById(@PathVariable Long todoId) {
        Todo todoToRemove = null;
        for(Todo todo : todolist) {
            if(todo.getId() == todoId) {
                todoToRemove = todo;
                break;
            }
        }

        if(todoToRemove != null) {
            todolist.remove(todoToRemove);
            String deleteSuccessMessage = "Todo deleted successfully";
            return ResponseEntity.status(HttpStatus.OK).body(deleteSuccessMessage);
        } else {
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(TODO_NOT_FOUND);
        }
    }
}

