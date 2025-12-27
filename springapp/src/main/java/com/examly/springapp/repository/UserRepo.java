package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.*;
import java.util.List;
import org.springframework.data.repository.query.Param;
@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    @Query("SELECT u FROM User u WHERE u.role = :role")
    List<User> findUsersByRole(@Param("role") String role);

    @Query("SELECT u FROM User u WHERE u.username = :username AND u.role = :role")
    List<User> findByUsernameAndRole(@Param("username") String username,@Param("role") String role);
}
