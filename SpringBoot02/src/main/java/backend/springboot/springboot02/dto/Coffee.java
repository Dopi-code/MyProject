package backend.springboot.springboot02.dto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="coffee")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Coffee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable =false, length = 50, unique = true)
    private String coffeeName;
    @Column(nullable = false)
    private int count;


}
