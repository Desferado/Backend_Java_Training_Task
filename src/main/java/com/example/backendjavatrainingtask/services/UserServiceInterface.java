package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;


import java.util.List;
import java.util.Optional;

public interface UserServiceInterface {

    default UserDTO createUserDTO(UserDTO userDTO) {
        return userDTO;
    }
   default UserDTO updateUserDTO(UserDTO newUserDTO) {
    return newUserDTO; }

    default Optional<UserDTO> deleteUserDTOById(Long id) {
    return Optional.empty();}

     List<UserDTO> getUsersDTO();

    Optional<UserDTO> findUserDTOById(Long id);
    Optional<CompanyDTO> findCompanyDTOByFirstNameAndLastName(String firstName, String lastName);

}
