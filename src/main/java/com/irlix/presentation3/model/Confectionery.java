package com.irlix.presentation3.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Confectionery кондитерское изделие
 */

@Entity
//@Data
//@Builder
@Getter
@Setter
@Table(name = "confectionery")
public class Confectionery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", unique = true, nullable = false)
    private long id;

    /**
     * Имя кондитерского изделия
     */
    @Column (name = "name", length = 50)
    private String name;

    /**
     * Цена кондитерского изделия
     */
    @Column (name = "price")
    private float price;

    /**
     * Калорийность
     */
    @Column (name = "calories")
    private float calories;

    /**
     * Используемые ингредиенты
     */
    @Column (name = "ingredients", length = 100)
    private String ingredients;

    /**
     * Связь с таблицей поставщиков
     */
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    /**
     * Связь с таблицей типов кондитерских изделий
     */
    @ManyToMany
    @JoinTable(name = "confectionery-type_confectionery",
            joinColumns = @JoinColumn(name = "confectionery_id"),
            inverseJoinColumns = @JoinColumn(name = "type_confectionery_id"))
    private List<TypeConfectionery> typeConfectioneryList;
}
