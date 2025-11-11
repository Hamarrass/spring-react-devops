package com.example.todoapi;


import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {
    private final TodoRepository repo;
    public TodoController(TodoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Todo> getAll() { return repo.findAll(); }

    @PostMapping
    public Todo add(@RequestBody Todo todo) { return repo.save(todo); }
}
