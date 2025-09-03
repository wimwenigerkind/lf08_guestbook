package group.wimdev.lf08_guestbook.controller;

import group.wimdev.lf08_guestbook.model.GuestbookEntry;
import group.wimdev.lf08_guestbook.repository.GuestbookEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/guestbook")
public class GuestbookEntryController {
    @Autowired
    private GuestbookEntryRepository repository;

    @PostMapping
    public ResponseEntity<GuestbookEntry> createGuestbookEntry(@RequestBody GuestbookEntry entry) {
        entry = this.repository.save(entry);
        return new ResponseEntity<>(entry, HttpStatus.CREATED);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<GuestbookEntry> findGuestbookEntryById(@PathVariable Long id) {
        Optional<GuestbookEntry> entry = this.repository.findById(id);
        if (entry.isPresent()) {
            return new ResponseEntity<>(entry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<Iterable<GuestbookEntry>> findAllGuestbookEntries(@RequestParam(required = false) Integer year) {
        if (year == null) {
            return ResponseEntity.ok((this.repository.findAllByOrderByIdDesc()));
        } else {
            return ResponseEntity.ok(this.repository.findAllByDateBetweenOrderByDateDesc(LocalDate.of(year, 1, 1), LocalDate.of(year, 12, 31)));
        }
    }

    @PutMapping
    public ResponseEntity<GuestbookEntry> updateGuestbookEntry(@RequestBody GuestbookEntry entryToUpdate) {
       Long id = entryToUpdate.getId();
       Optional<GuestbookEntry> response = this.repository.findById(id)
               .map(entry -> {
                   entry.setTitle(entryToUpdate.getTitle());
                   entry.setComment(entryToUpdate.getComment());
                   entry.setCommenter(entryToUpdate.getCommenter());
                   return this.repository.save(entry);
               });
       if (response.isPresent()) {
           return new ResponseEntity<>(response.get(), HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGuestbookEntry(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
