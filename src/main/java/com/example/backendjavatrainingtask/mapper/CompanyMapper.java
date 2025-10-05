package com.example.backendjavatrainingtask.mapper;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.models.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface CompanyMapper {
    CompanyMapper INSTANCE = Mappers.getMapper(CompanyMapper.class);
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "name", target = "name")
     Company CompanyDTOToCompany(CompanyDTO companyDTO);

    CompanyDTO toCompanyDTO(Company company);

}