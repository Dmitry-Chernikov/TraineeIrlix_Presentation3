package com.irlix.presentation3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Owner поставщик кондитерского изделия
 */

@Entity
//@Data
//@Builder
@Getter
@Setter
@Table(name = "owner")
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", unique = true, nullable = false)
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
    @Column(name = "mail", length = 50)
    @NotEmpty(message = "В ведите Email")
    @Email(message = "Email не правильный")
    private String mail;

    /**
     * Связь с таблицей поставщик кондитерского изделия
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
}
