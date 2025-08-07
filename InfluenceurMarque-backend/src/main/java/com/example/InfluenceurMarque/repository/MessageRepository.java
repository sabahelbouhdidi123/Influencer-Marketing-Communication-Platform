package com.example.InfluenceurMarque.repository;
import com.example.InfluenceurMarque.entity.Message;
import com.example.InfluenceurMarque.entity.UserProfile;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends GenericRepository<Message> {
    @Query("SELECT m FROM Message m WHERE m.sender = :user OR m.recipient = :user ORDER BY m.sentAt ASC")
    List<Message> findAllByUser(@Param("user") UserProfile user);
}
