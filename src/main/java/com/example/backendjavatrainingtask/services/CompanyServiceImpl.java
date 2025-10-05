package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.mapper.CompanyMapper;
import com.example.backendjavatrainingtask.mapper.UserMapper;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.repositories.CompanyRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompanyServiceImpl implements CompanyServiceInterface{
    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<CompanyDTO> getCompaniesDTO() {
        companyRepository.findAll();
        return companyRepository.findAll()
                .stream()
                .map(CompanyMapper.INSTANCE::toCompanyDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyDTO findCompanyDTOById(Long id) {
        return CompanyMapper.INSTANCE.toCompanyDTO(companyRepository.findCompanyById(id).orElse(null));
    }

    @Override
    public Optional<List<UserDTO>> findUsersByNameCompany(String name) {
          return companyRepository.findCompanyByName(name)
                .map(company -> company.getUserList()
                        .stream()
                        .map(UserMapper.INSTANCE::toUserDTO) // Применяем преобразование
                        .collect(Collectors.toList()));
    }




    @Override
    public Optional<CompanyDTO> createCompanyDTO(CompanyDTO companyDTO) {
        Company company = companyRepository.save(CompanyMapper.INSTANCE.CompanyDTOToCompany(companyDTO));
        return Optional.ofNullable(CompanyMapper.INSTANCE.toCompanyDTO(company));
    }

    @Override
    public Optional<CompanyDTO> findCompanyDTOByName(String name) {
        Optional<Company> company = companyRepository.findCompanyByName(name);
        return company.map(CompanyMapper.INSTANCE::toCompanyDTO);
    }

    @Override
    public Optional<CompanyDTO> updateCompanyDTO(Long id, CompanyDTO updatedCompanyDTO) {
        Optional<Company> existingCompanyOpt = companyRepository.findById(id);
        if (existingCompanyOpt.isEmpty()) {
            throw new EntityNotFoundException("Пользователь с ID " + id + " не найден");
        }
        Company existingCompany = existingCompanyOpt.get();
        existingCompany.setName(updatedCompanyDTO.getName());
        existingCompany.setBudget(updatedCompanyDTO.getBudget());
        companyRepository.save(existingCompany);
        return Optional.ofNullable(CompanyMapper.INSTANCE.toCompanyDTO(existingCompany));
    }
    @Override
    public CompanyDTO deleteCompanyDTOById(Long id) {
        CompanyDTO companyDTO = findCompanyDTOById(id);
        if (companyDTO == null) {
            return null;
        } else {
            companyRepository.deleteById(id);
            return companyDTO;
        }
    }
}
