package br.com.todolist.api.service;

import br.com.todolist.api.model.Task;
import br.com.todolist.api.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Habilita a integração do Mockito com o JUnit 5
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    // Cria um "mock" (um objeto falso) do TaskRepository.
    @Mock
    private TaskRepository taskRepository;
    // Cria uma instância real de TaskService e injeta os mocks (como o taskRepository) nela.
    @InjectMocks
    private TaskService taskService;
    private Task task;
    // Método que roda antes de cada teste para inicializar objetos comuns
    @BeforeEach
    void setUp() {
        task = new Task();
        task.setId(1L);
        task.setDescription("Test Task");
        task.setDone(false);
        task.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void testFindAllTasks() {

        // Defini o que o mock deve retornar quando seu método findAll() for chamado.
        when(taskRepository.findAll()).thenReturn(List.of(task));
        // Chama o método que quer testar.
        List<Task> tasks = taskService.findAllTasks();
        // Verifica se o resultado é o esperado.
        assertNotNull(tasks);
        assertEquals(1, tasks.size());
        assertEquals("Test Task", tasks.get(0).getDescription());

        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void testFindAllTasks_whenNoTasks_shouldReturnEmptyList() {
        // Arrange
        when(taskRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        List<Task> tasks = taskService.findAllTasks();

        // Assert
        assertNotNull(tasks);
        assertTrue(tasks.isEmpty());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void testSaveTask() {

        // Quando o método save for chamado com qualquer objeto Task, retorne o objeto 'task'.
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        // Act
        Task newTask = new Task();
        newTask.setDescription("Test Task");
        Task savedTask = taskService.saveTask(newTask);

        // Assert
        assertNotNull(savedTask);
        assertEquals("Test Task", savedTask.getDescription());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void testUpdateTask_whenTaskExists() {
        // Arrange
        Task updatedDetails = new Task();
        updatedDetails.setDescription("Updated Task");
        updatedDetails.setDone(true);

        // Simula que a tarefa com ID 1 foi encontrada no banco
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        // Simula a ação de salvar a tarefa atualizada
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        // Act
        Task result = taskService.updateTask(1L, updatedDetails);

        // Assert
        assertNotNull(result);
        assertEquals("Updated Task", result.getDescription());
        assertTrue(result.isDone());
        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void testUpdateTask_whenTaskNotFound_shouldThrowException() {
        // Arrange
        Task updatedDetails = new Task();
        updatedDetails.setDescription("Updated Task");

        // Simula que a tarefa com ID 1 NÃO foi encontrada
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        // Verifica se uma RuntimeException é lançada ao tentar atualizar uma tarefa inexistente.
        assertThrows(RuntimeException.class, () -> {
            taskService.updateTask(1L, updatedDetails);
        });

        // Garante que o método save NUNCA foi chamado
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testDeleteTask_whenTaskExists() {
        // Arrange
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        doNothing().when(taskRepository).delete(task);

        // Act
        taskService.deleteTask(1L);

        // Assert
        // Apenas verifica se o método delete foi chamado com o objeto correto.
        verify(taskRepository, times(1)).delete(task);
    }
}