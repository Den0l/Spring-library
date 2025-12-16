package com.example.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя сотрудника не может быть пустым")
    @Size(max = 100, message = "Имя сотрудника должно быть не более 100 символов")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Фамилия сотрудника не может быть пустой")
    @Size(max = 100, message = "Фамилия сотрудника должна быть не более 100 символов")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Size(max = 100, message = "Должность должна быть не более 100 символов")
    @Column(name = "position")
    private String position;

    @Email(message = "Email должен быть валидным")
    @NotBlank(message = "Email не может быть пустым")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Loan> loans;
}