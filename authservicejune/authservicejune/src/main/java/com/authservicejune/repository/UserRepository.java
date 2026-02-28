package com.authservicejune.repository;

import com.authservicejune.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);
    User findEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
