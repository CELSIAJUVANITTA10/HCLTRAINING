package com.example.helloworld.controller;

import com.example.helloworld.service.TodoService;
import com.example.helloworld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public ResponseEntity<List<Todo>> getTodos() {
        return new ResponseEntity<>(
                todoService.getTodos(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable long id) {
        try {
            Todo todo = todoService.getTodoByID(id);
            return new ResponseEntity<>(todo, HttpStatus.OK);
        } catch (RuntimeException exception) {
            return ResponseEntity.notFound().build();
        }
    }

//    @PostMapping("/create")
//    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
//        Todo createdTodo = todoService.createTodo(todo);
//        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
//    }

    @PostMapping("/create")
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        System.out.println("CREATE TODO CONTROLLER REACHED");

        Todo createdTodo = todoService.createTodo(todo);
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
    }



    @PutMapping
    public ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo) {
        Todo updatedTodo = todoService.updateTodo(todo);
        return new ResponseEntity<>(updatedTodo, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodoById(@PathVariable long id) {
        todoService.deleteTodoById(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodosPaged(
            @RequestParam int page,
            @RequestParam int size) {

        return new ResponseEntity<>(
                todoService.getALLTodosPages(page, size),
                HttpStatus.OK
        );
    }
}



//package com.example.helloworld.controller;
//
//import com.example.helloworld.models.Todo;
//import com.example.helloworld.service.TodoService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/v1/todo")
//@RequiredArgsConstructor
//public class TodoController {
//
//    private final TodoService todoService;
//
//    @GetMapping
//    public ResponseEntity<List<Todo>> getTodos() {
//        return ResponseEntity.ok(todoService.getTodos());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Todo> getTodoById(@PathVariable long id) {
//        Todo todo = todoService.getTodoByID(id);
//        return ResponseEntity.ok(todo);
//    }
//
//    @PostMapping("/create")
//    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
//        Todo createdTodo = todoService.createTodo(todo);
//        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Todo> updateTodoById(
//            @PathVariable long id,
//            @RequestBody Todo todo) {
//        Todo updatedTodo = todoService.updateTodo(id, todo);
//        return ResponseEntity.ok(updatedTodo);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteTodoById(@PathVariable long id) {
//        todoService.deleteTodoById(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @GetMapping("/page")
//    public ResponseEntity<Page<Todo>> getTodosPaged(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        if (page < 0 || size < 1 || size > 100) {
//            return ResponseEntity.badRequest().build();
//        }
//
//        return ResponseEntity.ok(
//                todoService.getALLTodosPages(page, size));
//    }
//}


