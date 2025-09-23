package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.JournalEntryRepo.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;


@Component
public class UserDetailServiceImp implements UserDetailsService {
    @Autowired
    private UserEntryRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User curUser = userRepo.findByuserName(username);
        if(curUser!=null){
            UserDetails userDetails = org.springframework.security.core.userdetails.User.builder().username(curUser.getUserName())
                    .password(curUser.getPassword())
                    .roles(curUser.getRoles().toArray(new String[0]))
                    .build();
            return userDetails;
        }
        throw new UsernameNotFoundException("nto found :"+username);
    }
}

//for authentication purpose
