package com.uvindu.spring_boot.spring_boot_test.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uvindu.spring_boot.spring_boot_test.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
