package com.example.myapplication.data.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "saved_items")
public class SavedItemEntity {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String title;
    private String content;
    private String type; // "job", "cover_letter", "ai_response", "roadmap"
    private long timestamp;

    public SavedItemEntity(String title, String content, String type, long timestamp) {
        this.title = title;
        this.content = content;
        this.type = type;
        this.timestamp = timestamp;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
