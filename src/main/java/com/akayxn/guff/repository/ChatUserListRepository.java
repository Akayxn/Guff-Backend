package com.akayxn.guff.repository;

import com.akayxn.guff.model.Chat;
import com.akayxn.guff.model.ChatUserList;
import com.akayxn.guff.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatUserListRepository extends JpaRepository<ChatUserList,Long> {

    boolean existsByChatAndUser(Chat chat, User user);

    List<ChatUserList> findByUser(User user);

    List<ChatUserList> findByChat(Chat chat);
}
