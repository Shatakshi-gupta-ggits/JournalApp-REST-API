package net.shatakshi.journalApp.controller;
import net.shatakshi.journalApp.entity.JournalEntry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEnteryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
        journalEntries.put(myEntry.getId(), myEntry);
        return ResponseEntity.ok(myEntry);
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable long myId) {
        JournalEntry entry = journalEntries.get(myId);
        if (entry == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entry);
    }

    @DeleteMapping("id/{myId}")
    public ResponseEntity<Void> deleteEntryById(@PathVariable long myId) {
        JournalEntry removedEntry = journalEntries.remove(myId);
        if (removedEntry == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("id/{id}")
    public ResponseEntity<JournalEntry> updateJournalById(@PathVariable long id, @RequestBody JournalEntry myEntry) {
        if (!journalEntries.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        journalEntries.put(id, myEntry);
        return ResponseEntity.ok(myEntry);
    }
}