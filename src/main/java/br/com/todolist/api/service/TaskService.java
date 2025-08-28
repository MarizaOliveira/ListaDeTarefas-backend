package br.com.todolist.api.service;

import br.com.todolist.api.model.Task;
import br.com.todolist.api.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service // Anotação que define esta classe como um serviço gerenciado pelo Spring
public class TaskService {

    @Autowired // Injeção de dependência: O Spring nos fornecerá uma instância de TaskRepository
    private TaskRepository taskRepository;

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com o id: " + id));

        task.setDescription(taskDetails.getDescription());
        task.setDone(taskDetails.isDone());

        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com o id: " + id));
        taskRepository.delete(task);
    }
}