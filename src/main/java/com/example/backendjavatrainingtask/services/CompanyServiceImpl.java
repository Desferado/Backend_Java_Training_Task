package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.repositories.CompanyRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyServiceInterface{
    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getCompanies() {
        companyRepository.findAll();
        return companyRepository.findAll();
    }

    @Override
    public Company findCompanyById(Long id) {
        return companyRepository.findCompanyById(id).orElse(null);
    }

    @Override
    public Optional<List<User>> findUsersByNameCompany(String name) {
        Optional<Company> company = companyRepository.findCompanyByName(name);
        return company.flatMap(company1 -> Optional.ofNullable(company1.getUserList()));
    }


    @Override
    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    public Optional<Company> findCompanyByName(String name) {
        return companyRepository.findCompanyByName(name);
    }

    @Override
    public Company updateCompany(Company company) {
        if (findCompanyById(company.getId()) == null) {
            return null;
        } else {
            return companyRepository.save(company);
        }
    }
    @Override
    public Company deleteCompanyById(Long id) {
        Company company = findCompanyById(id);
        if (company == null) {
            return null;
        } else {
            companyRepository.deleteCompanyById(id);
            return company;
        }
    }
}
