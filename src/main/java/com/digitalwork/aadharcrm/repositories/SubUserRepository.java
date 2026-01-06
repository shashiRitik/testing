package com.digitalwork.aadharcrm.repositories;

import com.digitalwork.aadharcrm.entities.SubUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubUserRepository extends JpaRepository<SubUser, Long> {
}
