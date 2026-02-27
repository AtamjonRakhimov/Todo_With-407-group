package uz.pdp.springfreameworkcore.todotaskwith407;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {
    private final TodoService todoService;
    private final TodoRepository todoRepository;

    public TodoController(TodoService todoService, TodoRepository todoRepository) {
        this.todoService = todoService;
        this.todoRepository = todoRepository;
    }

    @PostMapping("/save")
    public TodoModul save(@RequestBody TodoModul todoModul) {
        todoService.save(todoModul);
        return todoModul;
    }

    @GetMapping("/tasks")
    public List<TodoModul> findAll() {
        return todoService.findAll();
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        todoRepository.deleteById(id);
        return "Deleted";
    }
}
