package net.engineeringdigest.journalApp.Entity;


import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Date;

@Document(collection = "journal_Entrie")//conert to db instance talbe// equivalent of manog db document
public class journalEntry {
    //pojo plain old java object
    @Id//mapped as primary key
    private ObjectId id;
    private String title;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    private LocalDate date;
    private String content;


    public journalEntry(ObjectId id, String title, String content){
        this.id=id;
        this.content=content;
        this.title=title;
    }
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }


}
