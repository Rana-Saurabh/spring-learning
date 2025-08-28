package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Controller.JournalEntryController;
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

    public List<journalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    //findby id
    public Optional<journalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }
    //delte by id
    public void deleteById(ObjectId id){
        journalEntryRepository.deleteById(id);
    }

    public void saveEntry(journalEntry entry){
        journalEntryRepository.save(entry);
    }
}
