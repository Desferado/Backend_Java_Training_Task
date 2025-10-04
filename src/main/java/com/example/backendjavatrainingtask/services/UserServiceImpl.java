package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.mapper.CompanyMapper;
import com.example.backendjavatrainingtask.mapper.UserMapper;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserServiceInterface{
    private final UserRepository userRepository;
    private final CompanyServiceInterface companyServiceInterface;

    public UserServiceImpl(UserRepository userRepository, CompanyServiceInterface companyServiceInterface) {
        this.userRepository = userRepository;
        this.companyServiceInterface = companyServiceInterface;
    }

    @Override
    public List<UserDTO> getUsersDTO() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper.INSTANCE::toUserDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<UserDTO> findUserDTOById(Long id) {
        return Optional.ofNullable(UserMapper.INSTANCE.toUserDTO(userRepository.findUserById(id)));
    }


    public Optional<CompanyDTO> findCompanyDTOByFirstNameAndLastName(String firstName, String lastName) {
        Optional<User> optionalUser = userRepository.findUserByFirstNameAndLastName(firstName, lastName);
        if (optionalUser.isPresent()) {
            Long companyId = optionalUser.get().getCompany().getId();
            return Optional.ofNullable(companyServiceInterface.findCompanyDTOById(companyId));
        } else {
            return Optional.empty();
        }
    }

    @Override
    public UserDTO createUserDTO (UserDTO userDTO) {
      User user = UserMapper.INSTANCE.UserDTOToUser(userDTO);
      userRepository.save(user);
        return UserMapper.INSTANCE.toUserDTO(user);
    }
    @Override
    public UserDTO updateUserDTO (UserDTO userDTO) {
        if (findUserDTOById(userDTO.getId()).isEmpty()) {
            return null;
        } else {
            return createUserDTO(userDTO);
        }
    }
@Override
    public Optional<UserDTO> deleteUserDTOById(Long id) {
         Optional<UserDTO> userDTO = findUserDTOById(id);
        if (userDTO.isEmpty()) {
            return Optional.empty();
        } else {
            userRepository.deleteUserById(id);
            return userDTO;
        }
    }
}
