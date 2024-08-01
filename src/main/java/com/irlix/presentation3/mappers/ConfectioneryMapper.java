package com.irlix.presentation3.mappers;

import com.irlix.presentation3.dto.ConfectioneryDto;
import com.irlix.presentation3.model.Confectionery;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс ConfectioneryMapper
 */
@Mapper(componentModel = "spring")
public interface ConfectioneryMapper {
    //typeConfectionery.stream().map(TypeConfectioneryMapper::getName).collect(Collectors.toList());
    @Mapping(source = "supplier.nameOrganization", target = "nameOrganization")
    @Mapping(source = "typeConfectionery.name", target = "nameTypeConfectionery")

    ConfectioneryDto toDto(Confectionery confectionery);
    Confectionery toEntity(ConfectioneryDto confectioneryDto);
}
