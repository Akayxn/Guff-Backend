package com.akayxn.guff.repository;

import com.akayxn.guff.model.ChatUserList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatUserListRepository extends JpaRepository<ChatUserList,Long> {

}
