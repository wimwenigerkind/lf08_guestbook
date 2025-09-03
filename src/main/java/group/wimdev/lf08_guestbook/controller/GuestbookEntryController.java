package group.wimdev.lf08_guestbook.controller;

import group.wimdev.lf08_guestbook.model.GuestbookEntry;
import group.wimdev.lf08_guestbook.repository.GuestbookEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/guestbook")
public class GuestbookEntryController {
    @Autowired
    private GuestbookEntryRepository repository;

    @PostMapping
    public ResponseEntity<GuestbookEntry> createGuestbookEntry(@RequestBody GuestbookEntry entry) {
        entry = repository.save(entry);
        return new ResponseEntity<>(entry, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<GuestbookEntry> findGuestbookEntryById(@PathVariable Long id) {
        Optional <GuestbookEntry> entry = repository.findById(id);
        if (entry.isPresent()) {
            return new ResponseEntity<>(entry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<Iterable<GuestbookEntry>> findAllGuestbookEntries() {
        return ResponseEntity.ok((repository.findAllByOrderByIdDesc()));
    }
}
