package com.irlix.presentation3.mappers;

import com.irlix.presentation3.dto.OwnerDto;
import com.irlix.presentation3.model.Owner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс OwnerMapper
 */
@Mapper (componentModel = "spring")
public interface OwnerMapper {
    @Mapping(source = "supplier.nameOrganization", target = "nameOrganization")

    OwnerDto toDto(Owner owner);
    Owner  toEntity(OwnerDto ownerDto);
}
