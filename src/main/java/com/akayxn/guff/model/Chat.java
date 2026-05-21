package com.akayxn.guff.model;

import com.akayxn.guff.enums.ChatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "chat")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    @Enumerated(EnumType.STRING)
    private ChatType type;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "chat",cascade = CascadeType.ALL)
    private List<ChatUserList> chatUserList;

    @OneToMany(mappedBy = "chat",cascade = CascadeType.ALL)
    private  List<Message> messageList;

    @ManyToOne
    @JoinColumn(name = "created_by",nullable = false)
    private User createdBy;
}
