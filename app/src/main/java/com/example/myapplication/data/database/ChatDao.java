package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ChatDao {
    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    List<ChatMessageEntity> getAllMessages();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertMessage(ChatMessageEntity message);

    @Query("DELETE FROM chat_messages")
    void clearChat();
}
