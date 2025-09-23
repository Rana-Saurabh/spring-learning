package net.engineeringdigest.journalApp.Entity;


import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
public class User {

    @Id
    private ObjectId id;
    //unique username so used index true
    @Indexed(unique = true)//indexsing won't be done automaticcaly will have add spring.data.mongodb.auto-index-creation=true; in application properteis
    @NonNull
    private String userName;
    @NonNull
    private String password;
    //now to connect user with db use @dbref
    @DBRef
    private List<journalEntry> journalEntriesOfUser=new ArrayList<>();
    private  List<String> roles;
}
