package learnjpa.webservicetodo.Controller;


import learnjpa.webservicetodo.Controller.Response.TodoResponse;
import learnjpa.webservicetodo.Entity.Todo;
import learnjpa.webservicetodo.Repository.TodoRepository;
import learnjpa.webservicetodo.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class TodoController {
    public static String message ="hekk";
    @Autowired
    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("add-todo/{name}")
    public TodoResponse addTodo(@RequestBody Todo todo) {
        Todo save = todoService.save(todo);
        return new TodoResponse(String.format("true %s" ,message));
    }

    @GetMapping("list-todos/{name}")
    public List<Todo> listTodos(@PathVariable String name){
        return todoService.getAllTodos();
    }

    @GetMapping("detail-todo/{name}/{id}")
    public Todo detalTodo(@PathVariable String name, @PathVariable int id){
        return todoService.findById(id);
    }

    @DeleteMapping("delete-todo/{name}/{id}")
    public Todo deleteTodo(@PathVariable String name, @PathVariable int id){
        return todoService.deleteById(id);
    }

    @PutMapping("update-todo/{name}/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable String name,
                                           @PathVariable int id,
                                           @RequestBody Todo updateTodo) {
        return todoService.update((long) id, updateTodo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

        //return ResponseEntity.ok("z");
    }

}
