package com.irlix.presentation3.mappers;

import com.irlix.presentation3.dto.TypeConfectioneryDto;
import com.irlix.presentation3.model.Confectionery;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс TypeConfectionery
 */
@Mapper(componentModel = "spring")
public interface TypeConfectionery {
    @Mapping(source = "Confectionery.stream().map(Confectionery::getName).collect(Collectors.toList())", target = "nameConfectioneryList")

    TypeConfectioneryDto toDto(Confectionery confectionery);
    Confectionery toEntity(TypeConfectioneryDto typeConfectioneryDto);
}
