package com.irlix.presentation3.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс TypeConfectioneryDto
 */
@Getter
@Setter
public class TypeConfectioneryDto {

    private long id;

    /**
     * Наименование типа кондитерского изделия
     */
    private String name;

    /**
     * Описание кондитерского изделия
     */
    private String description;

    /**
     * Связь с таблицей кондитерские изделия
     */
    private List<String> nameConfectioneryList;
}
