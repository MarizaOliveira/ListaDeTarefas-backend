package br.com.todolist.api.repository;

import br.com.todolist.api.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Opcional, mas boa prática para indicar que é um repositório
public interface TaskRepository extends JpaRepository<Task, Long> {

}
