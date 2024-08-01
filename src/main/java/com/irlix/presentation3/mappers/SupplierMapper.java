package com.irlix.presentation3.mappers;

import com.irlix.presentation3.dto.SupplierDto;
import com.irlix.presentation3.model.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс SupplierMapper
 */
@Mapper(componentModel = "spring")
public interface SupplierMapper {
    @Mapping(source = "owner.name' 'owner.lastName", target = "ownerNameLastName")

    SupplierDto toDto(Supplier supplier);
    Supplier toEntity(SupplierDto supplierDto);
}
