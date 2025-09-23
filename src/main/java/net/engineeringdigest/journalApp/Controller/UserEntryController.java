package net.engineeringdigest.journalApp.Controller;


import net.engineeringdigest.journalApp.Entity.Quotes;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.JournalEntryRepo.UserEntryRepository;
import net.engineeringdigest.journalApp.Service.QuoteService;
import net.engineeringdigest.journalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserEntryController {

    @Autowired
    UserService userService;
    @Autowired
    UserEntryRepository userRepo;
    @Autowired
    QuoteService quoteService;

    @GetMapping
    public String getAllEntriesOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Quotes q  = quoteService.getQuote();
        return "HI" +username+  "here is Quote\n"+q.getAuthor()+" said "+q.getQuote();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable ObjectId id){
        Optional<User> idInDb=userService.getUserById(id);
        if(idInDb.isPresent()) return new ResponseEntity<>(idInDb.get(), HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
//
//    @PostMapping
//    public ResponseEntity<?> addUser(@RequestBody User user){
//        try{
//
//            userService.saveUser(user);
//            return new ResponseEntity<>(HttpStatus.CREATED);
//        }
//        catch (Exception e){
//                return new ResponseEntity<>("not exist",HttpStatus.BAD_REQUEST);
//        }
//    }

    @PutMapping
    public void updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User curUser = userService.findByuserName(username);
        if(curUser!=null){
            curUser.setUserName(user.getUserName());
            curUser.setPassword(user.getPassword());
            userService.saveUser(curUser);//will get updated in db since id is uniqu

        }
    }
    @DeleteMapping
    public void deleteUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String uname = authentication.getName();
        User byuserName = userService.findByuserName(uname);
        userRepo.deleteByuserName(byuserName.getUserName());
    }

}
