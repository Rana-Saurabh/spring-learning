package net.engineeringdigest.journalApp.Controller;


import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.Entity.journalEntry;
import net.engineeringdigest.journalApp.Service.UserService;
import net.engineeringdigest.journalApp.Service.journalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private journalEntryService journalEntryService;

    @Autowired
    private UserService userService;


    @GetMapping()
    public ResponseEntity<?> getAll(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();

        User user = userService.findByuserName(userName);
        List<journalEntry> allEntries = user.getJournalEntriesOfUser();
        if(allEntries!=null && !allEntries.isEmpty()) return new ResponseEntity<>(allEntries,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
//    findbyid
//    @GetMapping("/{a}")
//    public ResponseEntity<journalEntry> getById(@PathVariable ObjectId a){
//        Optional<journalEntry> journalEntryResponse = journalEntryService.findById(a);
//        if(journalEntryResponse.isPresent()){
//            return new ResponseEntity<>(journalEntryResponse.get(), HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }

    //deleteby id
    @DeleteMapping("/{userName}/{id}")
    public void deleteById(@PathVariable ObjectId id,@PathVariable String userName){
        User curUser = userService.findByuserName(userName);
//        curUser.getJournalEntriesOfUser().
        journalEntryService.deleteById(id,userName);
    }


    @PostMapping()
    public void putEntry(@RequestBody journalEntry body){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
//        User curuser = userService.findByuserName(userName);

        body.setDate(LocalDate.now());
       journalEntryService.saveEntry(body,userName);
    }
}
