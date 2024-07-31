package com.irlix.presentation3.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Supplier владелец компании поставщика
 */

@Entity(name = "supplier")
//@Data
//@Builder
//@Getter
//@Setter
@Table(name = "supplier")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private long id;

    /**
     * Наименование организации поставщика
     */
    @Column(name = "name_organization", length = 50)
    @NotEmpty(message = "В ведите название организации")
    @Size(min=2, max=50, message = "Длина названия от 2 до 50 символов")
    private String nameOrganization;

    /**
     * Адрес организации поставщика
     */
    @Column(name = "address", length = 100)
    @NotEmpty(message = "В ведите адрес организации")
    @Size(min=2, max=100, message = "Длина адреса от 2 до 50 символов")
    private String address;


    /**
     * Связь с таблицей владельцев
     */
    @OneToOne
    private Owner owner;

    /**
     * Связь с таблицей кондитерские изделия
     */
    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Confectionery> confectioneryList;

}
