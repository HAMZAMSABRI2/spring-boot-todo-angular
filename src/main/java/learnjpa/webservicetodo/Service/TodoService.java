package learnjpa.webservicetodo.Service;

import learnjpa.webservicetodo.Entity.Todo;
import learnjpa.webservicetodo.Repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private TodoRepository TodoRepository;

    public TodoService(TodoRepository TodoRepository) {
        this.TodoRepository = TodoRepository;
    }

    public Todo save(Todo todo){
        return TodoRepository.save(todo);
    }

    public List <Todo> getAllTodos(){
        return TodoRepository.findAll();
    }

    public Todo findById(int id){
        return TodoRepository.findById((long) id).get();
    }

    public Todo deleteById(int id){
        Todo todo = TodoRepository.findById((long) id).orElse(null) ;
        if(todo != null){
            TodoRepository.deleteById((long) id);
        }
        return todo;
    }

    public Optional<Todo> update(Long id, Todo todo){
        return TodoRepository.findById((long) id).map(updateTodo->{
            updateTodo.setDescription(updateTodo.getDescription());
            updateTodo.setDone(updateTodo.isDone());
            updateTodo.setDate(updateTodo.getDate());
            return TodoRepository.save(updateTodo);
        });
    }
}
