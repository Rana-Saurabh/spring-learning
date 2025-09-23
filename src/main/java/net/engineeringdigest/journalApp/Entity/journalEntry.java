package net.engineeringdigest.journalApp.Entity;


import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Date;

@Document(collection = "journal_Entrie")//conert to db instance talbe// equivalent of manog db document
@Getter
@Setter
public class journalEntry {
    //pojo plain old java object
    @Id//mapped as primary key
    private ObjectId id;
    @NonNull
    private String title;
    private LocalDate date;
    private String content;





}
