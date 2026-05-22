package com.akayxn.guff.repository;

import com.akayxn.guff.model.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message,String> {
    Page<Message> findByChatId(String chatId, Pageable pageable);
}
