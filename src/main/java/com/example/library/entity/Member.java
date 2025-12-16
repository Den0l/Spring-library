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
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя читателя не может быть пустым")
    @Size(max = 100, message = "Имя читателя должно быть не более 100 символов")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Фамилия читателя не может быть пустой")
    @Size(max = 100, message = "Фамилия читателя должна быть не более 100 символов")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Email(message = "Email должен быть валидным")
    @NotBlank(message = "Email не может быть пустым")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Size(max = 20, message = "Телефон должен быть не более 20 символов")
    @Column(name = "phone")
    private String phone;

    @Size(max = 500, message = "Адрес должен быть не более 500 символов")
    @Column(name = "address")
    private String address;

    @OneToMany(mappedBy = "member", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Loan> loans;

    @OneToMany(mappedBy = "member", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Reservation> reservations;
}