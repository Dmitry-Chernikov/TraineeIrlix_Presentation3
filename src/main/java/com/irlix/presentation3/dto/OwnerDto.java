package com.irlix.presentation3.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс OwnerDto
 */
@Getter
@Setter
public class OwnerDto{
    private long id;

    /**
     * Имя владельца
     */
    private String name;

    /**
     * Фамилия владельца
     */
    private  String lastName;

    /**
     * Номер телефона владельца
     */
    private String phoneNumber;

    /**
     * Электронный адрес почтового ящика
     */
    private String mail;

    /**
     * Связь с таблицей поставщик кондитерского изделия
     */
    private String nameOrganization;
}
