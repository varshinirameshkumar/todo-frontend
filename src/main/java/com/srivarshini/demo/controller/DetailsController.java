package com.srivarshini.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.srivarshini.demo.entity.Todo;
import com.srivarshini.demo.repository.TodoRepository;

@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/api")
public class DetailsController {

    @Autowired
    private TodoRepository todoRepo;

    @PostMapping("/todo")
    public ResponseEntity<Todo> addTask(@RequestBody Todo todo) {
        if (todo.getTask() == null || todo.getTask().trim().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(todoRepo.save(todo), HttpStatus.CREATED);
    }

    @GetMapping("/todos")
    public List<Todo> getAllTodos() {
        return todoRepo.findAll();
    }

    @PutMapping("/todo/{id}")
    public ResponseEntity<Todo> updateTask(@PathVariable Long id, @RequestBody Todo todoDetails) {
        return todoRepo.findById(id)
            .map(todo -> {
                todo.setTask(todoDetails.getTask());
                todo.setCompleted(todoDetails.isCompleted());
                return new ResponseEntity<>(todoRepo.save(todo), HttpStatus.OK);
            })
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/todo/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        if (!todoRepo.existsById(id)) {
            return new ResponseEntity<>("Task Not Found", HttpStatus.NOT_FOUND);
        }
        todoRepo.deleteById(id);
        return new ResponseEntity<>("Deleted Successfully!", HttpStatus.OK);
    }
}