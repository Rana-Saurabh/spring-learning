package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.JournalEntryRepo.UserEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {


    private  static final PasswordEncoder encode = new BCryptPasswordEncoder();
    @Autowired
    UserEntryRepository userRepo;
    public void saveUser(User u){
        u.setPassword(encode.encode(u.getPassword()));
        u.setRoles(Arrays.asList("User"));
        userRepo.save(u);
    }
    public void saveUserAfterUpdatingEntry(User u){
//        u.setPassword(encode.encode(u.getPassword()));
//        u.setRoles(Arrays.asList("User"));
        userRepo.save(u);
    }
    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

    public Optional<User> getUserById(ObjectId id ){
        return userRepo.findById(id);
    }
    public void deleteById(ObjectId id){
        userRepo.deleteById(id);
    }
    public User findByuserName(String name){
        return userRepo.findByuserName(name);
    }

}
