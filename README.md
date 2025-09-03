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

### updateGuestbookEntry
```shell
xh PUT http://localhost:8080/api/v1/guestbook id:=1 title="Updated Title" comment="Updated Comment" commenter="Wim"
```

### deleteGuestbookEntry
```shell
xh DELETE http://localhost:8080/api/v1/guestbook/1
```