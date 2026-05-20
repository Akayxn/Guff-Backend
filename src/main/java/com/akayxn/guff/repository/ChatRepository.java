package com.akayxn.guff.repository;

import com.akayxn.guff.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat,String> {


    Optional<Chat> findByName(String name);

    boolean existsByName(String name);
}
