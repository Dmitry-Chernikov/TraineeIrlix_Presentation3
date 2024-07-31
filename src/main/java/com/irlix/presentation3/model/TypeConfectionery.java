package com.irlix.presentation3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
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
 * Класс TypeConfectioneryMapper тип кондитерского изделия
 */
//@NoArgsConstructor
@Entity(name = "type_confectionery")
//@Data
//@Builder
//@Getter
//@Setter
@Table(name = "type_confectionery")
public class TypeConfectionery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private long id;

    /**
     * Наименование типа кондитерского изделия
     */
    @Column (name = "name", length = 50)
    @NotEmpty(message = "В ведите имя типа изделия")
    @Size(min=2, max=50, message = "Длина имени от 2 до 50 символов")
    private String name;

    /**
     * Описание кондитерского изделия
     */
    @Column (name = "description", length = 100)
    @Size(min=2, max=50, message = "Длина описания от 2 до 50 символов")
    private String description;

    /**
     * Связь с таблицей кондитерские изделия
     */
    @ManyToMany(mappedBy = "typeConfectioneryList")
    private List<Confectionery> confectioneryList;
}
