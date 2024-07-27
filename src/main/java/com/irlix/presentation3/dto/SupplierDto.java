package com.irlix.presentation3.dto;

import com.irlix.presentation3.model.Confectionery;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс SupplierDto
 */
@Getter
@Setter
public class SupplierDto {

    private long id;

    /**
     * Наименование организации поставщика
     */
    private String nameOrganization;

    /**
     * Адрес организации поставщика
     */
    private String address;

    /**
     * Связь с таблицей владельцев
     */
    private String  ownerNameLastName;

    /**
     * Связь с таблицей кондитерские изделия
     */
    private List<Confectionery> confectioneryList;
}
