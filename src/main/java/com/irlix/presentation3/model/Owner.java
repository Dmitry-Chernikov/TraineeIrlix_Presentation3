package com.irlix.presentation3.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Owner поставщик кондитерского изделия
 */

@Entity(name = "owner")
//@Data
//@Builder
//@Getter
//@Setter
@Table(name = "owner")
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private long id;

    /**
     * Имя владельца
     */
    @Column(name = "name", length = 50)
    @NotEmpty(message = "В ведите имя")
    @Size(min=2, max=50, message = "Длина имени от 2 до 50 символов")
    private String name;

    /**
     * Фамилия владельца
     */
    @Column(name = "last_name", length = 50)
    @NotEmpty(message = "В ведите фамилию")
    @Size(min=2, max=50, message = "Длина имени от 2 до 50 символов")
    private  String lastName;

    /**
     * Номер телефона владельца
     */
    @Column(name = "phone_number", length = 50)
    private String phoneNumber;

    /**
     * Электронный адрес почтового ящика
     */
    @Column(name = "email", length = 50)
    @NotEmpty(message = "В ведите Email")
    @Email(message = "Email не правильный")
    private String email;

    @OneToOne(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Supplier supplier;
}
