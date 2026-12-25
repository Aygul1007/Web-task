# ANSWERS

## 2.3 What happens without @Valid

Request: `{"title":"","author":"","isbn":"123","pages":0}`

- With `@Valid`: status **400**, the answer has a message for all four fields, the book is not saved.
- Without `@Valid`: status **200**, the answer is `{"id":1,"title":"","author":"","available":true}`.
  `GET /api/books` then shows this empty book, so it really went into the database.

Reason: the annotations in `CreateBookRequest` only describe the rules. `@Valid` is the command to check them.
If there is no command, Spring creates the object from JSON and calls the method immediately.

Picture: `screenshots/task-2.3-without-valid.png` (this version ran on port 8082).

## 4.2 JWT

| Field | Value |
|---|---|
| `sub` | `anna` |
| `role` | `USER` |

No password or key was needed to read them.

## 4.3 Questions

1. **Authentication and authorization.**
   Authentication checks who the person is, authorization checks what this person may do.
   At the university a student card proves that I am a student (authentication).
   With this card I can enter the library, but not the room with exam papers (authorization).

2. **401 and 403.**
   401 means "log in first": the server does not know the user.
   403 means "you are logged in, but this is not for you": the user has no right to do it.

3. **Filter chain.**
   These are filters that stand between the request and the controller. Each filter does one check and passes the request on or stops it.
   They work first because a stranger must be stopped before our code starts to do something with the data.

4. **Hash of a password.**
   A hash works only in one direction: from the password we get the hash, but not back.
   So if the database is stolen, the passwords are still not known. To check a login, the server makes a hash again and compares.

5. **Three parts of a JWT.**
   Header (type of the signature), payload (information about the user), signature.
   The signature shows that nobody changed the token. If a user writes `ADMIN` in place of `USER`, the signature becomes wrong.

6. **Short life and refresh token.**
   The server usually does not remember the tokens it gave, so it is hard to cancel a stolen one. It is safer when it stops working soon.
   The refresh token is kept for longer and has one job: to ask for a new short token without entering the password.

7. **No password in a JWT.**
   The payload is only Base64 text, not a secret. Subtask 4.2 shows it: everybody who gets the token can read what is inside.
