package backend.springboot.springboot01.model.dto;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="employee")
@NoArgsConstructor //
@AllArgsConstructor//
@Getter//
@Setter//
@ToString//
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//
    private Long id;
    @Column
    private String name;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
