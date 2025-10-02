package com.example.backendjavatrainingtask.repositories;
import com.example.backendjavatrainingtask.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    default void deleteUserById(Long id) {
    }
    default User save(User user){
        return user;
    }
    User findUserById(Long id);
    @Query("SELECT u FROM User u WHERE u.firstName = ?1 AND u.lastName = ?2")
    Optional<User> findUserByFirstNameAndLastName(String firstName, String lastName);
}
