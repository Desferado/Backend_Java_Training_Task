package com.example.backendjavatrainingtask.repositories;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    default void deleteUserById(Long id) {
    }
    Optional<User> findUserById(Long id);
    @Query("SELECT u FROM User u WHERE u.firstName = ?1 AND u.secondName = ?2")
    Optional<User> findUserByFirstNameAndSecondName(String firstName, String secondName);
}
