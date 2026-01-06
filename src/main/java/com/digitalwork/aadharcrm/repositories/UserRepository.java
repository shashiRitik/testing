package com.digitalwork.aadharcrm.repositories;

import com.digitalwork.aadharcrm.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
