package com.irlix.presentation3.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Owner поставщик кондитерского изделия
 */

@Entity
@Data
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
    private String name;

    /**
     * Фамилия владельца
     */
    @Column(name = "last_name", length = 50)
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
    private String mail;

    /**
     * Связь с таблицей поставщик кондитерского изделия
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
}
