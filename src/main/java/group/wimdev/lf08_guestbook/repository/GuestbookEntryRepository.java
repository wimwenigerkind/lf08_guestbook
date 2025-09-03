package group.wimdev.lf08_guestbook.repository;

import group.wimdev.lf08_guestbook.model.GuestbookEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface GuestbookEntryRepository extends JpaRepository<GuestbookEntry, Long> {
    public List<GuestbookEntry> findAllByOrderByIdDesc();
    public List<GuestbookEntry> findAllByDateBetweenOrderByDateDesc(LocalDate first, LocalDate second);
}
