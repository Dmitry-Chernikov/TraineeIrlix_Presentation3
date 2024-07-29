package com.irlix.presentation3.mappers;

import com.irlix.presentation3.dto.TypeConfectioneryDto;
import com.irlix.presentation3.model.TypeConfectionery;
import org.mapstruct.Mapper;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс TypeConfectioneryMapper
 */
@Mapper(componentModel = "spring")
public interface TypeConfectioneryMapper {
    //@Mapping(source = "Confectionery.stream().map(Confectionery::getName).collect(Collectors.toList())", target = "nameConfectioneryList")

    TypeConfectioneryDto toDto(TypeConfectionery typeConfectionery);
    TypeConfectionery toEntity(TypeConfectioneryDto typeConfectioneryDto);
}
