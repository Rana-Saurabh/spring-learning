//package net.engineeringdigest.journalApp.Controller;
//
//
//import net.engineeringdigest.journalApp.Entity.journalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("entry")
//public class JournalEntryController2 {
//    private Map<Long, journalEntry> journalEntries = new HashMap<>();
//    @GetMapping()
//    public List<journalEntry> getAll(){
//        return new ArrayList<>(journalEntries.values());
//    }
//
//    @GetMapping("/{a}")
//    public journalEntry getById(@PathVariable long a){
//        if(!journalEntries.containsKey(a)) return new journalEntry(-1,"not entry foudn","empty");
//        return journalEntries.get(a);
//    }
//    @PutMapping
//    public boolean putEntry(@RequestBody journalEntry body){
//        if(journalEntries.containsKey(body.getId())) return false;
//        journalEntries.put(body.getId(),body);
//        return true;
//    }
//}
