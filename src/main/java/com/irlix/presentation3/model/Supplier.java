package com.irlix.presentation3.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Supplier владелец компании поставщика
 */

@Entity
@Data
@Table(name = "supplier")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", unique = true, nullable = false)
    private long id;

    /**
     * Наименование организации поставщика
     */
    @Column(name = "name_organization", length = 50)
    private String nameOrganization;

    /**
     * Адрес организации поставщика
     */
    @Column(name = "address", length = 100)
    private String address;


    /**
     * Связь с таблицей владельцев
     */
    @OneToOne(mappedBy = "supplier", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Owner owner;

    /**
     * Связь с таблицей кондитерские изделия
     */
    @OneToMany(mappedBy = "", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Confectionery> confectioneryList;

}
