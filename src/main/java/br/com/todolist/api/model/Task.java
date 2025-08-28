package br.com.todolist.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity // Anotação que informa ao JPA que esta classe é uma entidade
@Table(name = "tasks") // Define o nome da tabela no banco de dados
@Data // Anotação do Lombok que gera Getters, Setters, toString, equals, etc.
@NoArgsConstructor // Anotação do Lombok que gera um construtor sem argumentos
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private boolean done = false;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}