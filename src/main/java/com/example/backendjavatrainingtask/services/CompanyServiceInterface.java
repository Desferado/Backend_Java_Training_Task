package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;


import java.util.List;
import java.util.Optional;

public interface CompanyServiceInterface {
    default Optional<CompanyDTO> createCompanyDTO(CompanyDTO companyDTO) {
    return Optional.ofNullable(companyDTO); }
    Optional<CompanyDTO> findCompanyDTOByName(String name);
    default Optional<CompanyDTO> updateCompanyDTO(CompanyDTO newCompany) {
    return Optional.ofNullable(newCompany);}

    default CompanyDTO deleteCompanyDTOById(Long id) {
    return  null;}

    List<CompanyDTO> getCompaniesDTO();

    CompanyDTO findCompanyDTOById(Long id);
    Optional<List<UserDTO>> findUsersByNameCompany(String name);

}
