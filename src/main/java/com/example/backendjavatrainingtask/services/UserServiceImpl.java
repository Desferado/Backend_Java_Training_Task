package com.example.backendjavatrainingtask.services;

import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserServiceImpl implements UserServiceInterface{
    private final UserRepository userRepository;
    private final CompanyServiceInterface companyServiceInterface;

    public UserServiceImpl(UserRepository userRepository, CompanyServiceInterface companyServiceInterface) {
        this.userRepository = userRepository;
        this.companyServiceInterface = companyServiceInterface;
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }
    @Override
    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }


    public Optional<Company> findCompanyByFirstNameAndSecondName(String firstName, String secondName) {
        Optional<User> optionalUser = userRepository.findUserByFirstNameAndSecondName(firstName, secondName);
        return optionalUser.flatMap(user -> Optional.ofNullable(companyServiceInterface.findCompanyById(user.getCompany().getId())));
    }


    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }
    @Override
    public User updateUser(User user) {
        if (findUserById(user.getId()).isEmpty()) {
            return null;
        } else {
            return userRepository.save(user);
        }
    }
@Override
    public Optional<User> deleteUserById(Long id) {
        Optional<User> user = findUserById(id);
        if (user.isEmpty()) {
            return Optional.empty();
        } else {
            userRepository.deleteUserById(id);
            return user;
        }
    }
}
