package uz.pdp.springfreameworkcore.todotaskwith407;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    public void save(TodoModul todoModul) {
        todoRepository.save(todoModul);
    }
    public List<TodoModul> findAll() {
        return todoRepository.findAll();
    }

}
