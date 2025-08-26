package learnjpa.webservicetodo.Repository;

import learnjpa.webservicetodo.Entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {
}
