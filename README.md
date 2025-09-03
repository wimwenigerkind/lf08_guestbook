# LF08 Guestbook

## GuestbookEntry

### createGuestbookEntry
```shell
xh http://localhost:8080/api/v1/guestbook title="My Guestbook Entry" comment="Cool Guestbook" commenter=Wim
```

### findGuestbookEntryById
```shell
xh http://localhost:8080/api/v1/guestbook/1
```

### findAllGuestbookEntries
```shell
xh http://localhost:8080/api/v1/guestbook
```

```shell
xh "http://localhost:8080/api/v1/guestbook?year=2025"
```