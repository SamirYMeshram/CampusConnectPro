# Testing Strategy

## Unit tests to add next
- Use cases: create post, submit complaint, event registration, chat send message.
- Repository: fake repository snapshot updates.
- Validation: roll number, email, note upload metadata and marketplace price.

## ViewModel tests
- Initial state loads snapshot.
- Create actions update lists.
- Error events are emitted on repository failure.

## UI tests
- Onboarding reaches login.
- Home quick action opens target screen.
- Complaint form creates a new ticket.
- Event registration opens QR pass.
- Chat sends a new message.

## Firebase emulator tests
- Verified user can create post.
- Blocked user cannot create post/listing/message.
- User cannot change own role/verified/blocked fields.
- Chat messages visible only to participants.
- Complaint identity is protected.
