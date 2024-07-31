package com.irlix.presentation3.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.List;

/**
 * Create by dmitry on 26.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 26.07.2024
 * @project : ConfectioneryFactory
 * Класс Confectionery кондитерское изделие
 */

@Entity(name = "confectionery")
//@Data
//@Builder
//@Getter
//@Setter
@Table(name = "confectionery")
public class Confectionery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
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
    @JoinTable(name = "confectionery-many_type_confectionery_has_many_confectionery",
            joinColumns = @JoinColumn(name = "id_confectionery"),
            inverseJoinColumns = @JoinColumn(name = "id_type_confectionery"))
    private List<TypeConfectionery> typeConfectioneryList;
}
