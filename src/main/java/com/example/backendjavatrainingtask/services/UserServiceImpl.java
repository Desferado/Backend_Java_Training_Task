package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.mapper.UserMapper;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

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
      User dtoToUser = UserMapper.INSTANCE.UserDTOToUser(userDTO);
      User user = userRepository.save(dtoToUser);
        return UserMapper.INSTANCE.toUserDTO(user);
    }
    @Override
    public UserDTO updateUserDTO (Long id, UserDTO updatedUserDTO) {
        Optional<User> existingUserOpt = userRepository.findById(id);
        if (existingUserOpt.isEmpty()) {
            throw new EntityNotFoundException("Пользователь с ID " + id + " не найден");
        }
        User existingUser = existingUserOpt.get();
        existingUser.setFirstName(updatedUserDTO.getFirstName());
        existingUser.setLastName(updatedUserDTO.getLastName());
        existingUser.setPhone(updatedUserDTO.getPhone());
        userRepository.save(existingUser);
        return UserMapper.INSTANCE.toUserDTO(existingUser);
    }
@Override
public Optional<UserDTO> deleteUserDTOById(Long id) {
    Optional<UserDTO> userDTO = findUserDTOById(id);
    if (userDTO.isEmpty()) {
        return Optional.empty();
    } else {
        userRepository.deleteById(id); // Используем стандартный метод удаления
        return userDTO;
    }
}


}
