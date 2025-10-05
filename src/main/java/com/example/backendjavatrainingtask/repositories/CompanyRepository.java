package com.example.backendjavatrainingtask.repositories;

import com.example.backendjavatrainingtask.models.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findCompanyById(Long id);
    Optional<Company> findCompanyByName(String name);


    void deleteCompanyById(Long id);
}
