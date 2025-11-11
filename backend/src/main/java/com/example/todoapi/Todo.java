package com.example.todoapi;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private boolean completed;
}
