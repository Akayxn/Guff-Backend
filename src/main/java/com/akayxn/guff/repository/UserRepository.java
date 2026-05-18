package com.akayxn.guff.repository;

import com.akayxn.guff.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {

    User findByEmail(String email);

    User findByUsername(String username);

    boolean existsByEmailAndUsername(String username,String email);
}
