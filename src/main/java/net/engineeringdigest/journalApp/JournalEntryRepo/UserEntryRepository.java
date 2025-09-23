package net.engineeringdigest.journalApp.JournalEntryRepo;

import net.engineeringdigest.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEntryRepository extends MongoRepository<User, ObjectId> {
    User findByuserName(String name);


    void deleteByuserName(String byuserName);
}
