package com.userregistrationsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.userregistrationsystem.dto.User;

@Repository
public interface UserRepository extends JpaRepository <User, Long> 
{
	User findByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);

}
