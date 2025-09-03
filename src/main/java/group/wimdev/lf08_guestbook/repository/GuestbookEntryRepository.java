package group.wimdev.lf08_guestbook.repository;

import group.wimdev.lf08_guestbook.model.GuestbookEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestbookEntryRepository extends JpaRepository<GuestbookEntry, Long> {
}
