package net.engineeringdigest.journalApp.Controller;


import net.engineeringdigest.journalApp.Entity.journalEntry;
import net.engineeringdigest.journalApp.Service.journalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("entry")
public class JournalEntryController {

    @Autowired
    private journalEntryService journalEntryService;



    @GetMapping()
    public List<journalEntry> getAll(){
        return journalEntryService.getAll();
    }
//    findbyid
    @GetMapping("/{a}")
    public ResponseEntity<journalEntry> getById(@PathVariable ObjectId a){
        Optional<journalEntry> journalEntryResponse = journalEntryService.findById(a);
        if(journalEntryResponse.isPresent()){
            return new ResponseEntity<>(journalEntryResponse.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //deleteby id
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable ObjectId id){
        journalEntryService.deleteById(id);
    }


    @PostMapping
    public void putEntry(@RequestBody journalEntry body){
        body.setDate(LocalDate.now());
       journalEntryService.saveEntry(body);
    }
}
