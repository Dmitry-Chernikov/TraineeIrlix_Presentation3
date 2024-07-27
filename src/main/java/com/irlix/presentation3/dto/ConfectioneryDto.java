package com.irlix.presentation3.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс ConfectioneryDto
 */
@Getter
@Setter
public class ConfectioneryDto {

    private long id;

    /**
     * Имя кондитерского изделия
     */
    private String name;

    /**
     * Цена кондитерского изделия
     */
    private float price;

    /**
     * Калорийность
     */
    private float calories;

    /**
     * Используемые ингредиенты
     */
    private String ingredients;

    /**
     * Связь с таблицей поставщиков
     */
    private String nameOrganization;

    /**
     * Связь с таблицей типов кондитерских изделий
     */
    private String nameTypeConfectionery;
}
