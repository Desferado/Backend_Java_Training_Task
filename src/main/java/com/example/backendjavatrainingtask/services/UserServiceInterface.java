package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;


import java.util.List;
import java.util.Optional;

public interface UserServiceInterface {

    default User createUser(User user) {
        return user;
    }
   default User updateUser(User newUser) {
    return newUser; }

    default Optional<User> deleteUserById(Long id) {
    return null;}

     List<User> getUsers();

    Optional<User> findUserById(Long id);
    Optional<Company> findCompanyByFirstNameAndSecondName(String firstName, String secondName);

}
