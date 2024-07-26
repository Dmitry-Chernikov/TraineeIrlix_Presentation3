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
 * Класс TypeConfectionery тип кондитерского изделия
 */

@Entity
@Table(name = "type_confectionery")
@Data
public class TypeConfectionery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", unique = true, nullable = false)
    private long id;

    /**
     * Наименование типа кондитерского изделия
     */
    @Column (name = "name", length = 50)
    private String name;

    /**
     * Описание кондитерского изделия
     */
    @Column (name = "description", length = 100)
    private String description;

    /**
     * Связь с таблицей кондитерские изделия
     */
    @ManyToMany(mappedBy = "typeConfectioneryList")
    private List<Confectionery> confectioneryList;
}
