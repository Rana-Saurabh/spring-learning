package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.Entity.journalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import  net.engineeringdigest.journalApp.JournalEntryRepo.journalEntryRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class journalEntryService {

    @Autowired//di
    private journalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;

    public List<journalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    //findby id
    public Optional<journalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }
    //delte by id
    public void deleteById(ObjectId id, String userName){
        User user =userService.findByuserName(userName);
        user.getJournalEntriesOfUser().removeIf(x->x.getId().equals(id));
        userService.saveUser(user);
        journalEntryRepository.deleteById(id);
    }

    public void saveEntry(journalEntry entry,String userName){
        User user =userService.findByuserName(userName);
        user.getJournalEntriesOfUser().add(entry);

        journalEntryRepository.save(entry);
        userService.saveUserAfterUpdatingEntry(user);//important otherwise entry is added only in list not in database
    }
}
