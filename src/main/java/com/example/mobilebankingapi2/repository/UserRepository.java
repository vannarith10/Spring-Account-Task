package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {
}
