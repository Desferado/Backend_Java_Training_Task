package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;


import java.util.List;
import java.util.Optional;

public interface CompanyServiceInterface {
    default Company createCompany(Company company) {
    return company; }
    Optional<Company> findCompanyByName(String name);
    default Company updateCompany(Company newCompany) {
    return newCompany;}

    default Company deleteCompanyById(Long id) {
    return  null;}

    List<Company> getCompanies();

    Company findCompanyById(Long id);
    Optional<List<User>> findUsersByNameCompany(String name);

}
