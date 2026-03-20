# SwiftNote 📝
 
A Google Keep-style notes app built with Jetpack Compose and modern Android architecture.
 
---
## Features
- 📝 Add, Edit, Delete notes
- 🔔 Set reminders with Date & Time picker
- ⏰ Exact alarm notifications via AlarmManager
- 💾 Local storage with Room database
- 🕐 Timestamp displayed on each note
 
---
 
## Tech Stack
| Tool | Purpose |
|------|---------|
| Jetpack Compose | UI |
| MVVM | Architecture |
| Room | Local database |
| StateFlow | State management |
| AlarmManager | Exact reminder notifications |
| Navigation Compose | Screen navigation |
| Coroutines | Async operations |
 
---
 
## Architecture
```
UI (Composables)
    ↓ collectAsState()
ViewModel (NoteViewModel)
    ↓ StateFlow
Repository (NoteRepository)
    ↓ suspend fun
DAO (NoteDao)
    ↓
Room Database
```
 
---
 
## Notification Flow
```
User sets Date + Time
    ↓
AlarmManager.setExactAndAllowWhileIdle()
    ↓
ReminderReceiver (BroadcastReceiver)
    ↓
NotificationCompat shows reminder
```
 
---
 
## Getting Started
1. Clone the repo
```bash
git clone https://github.com/CSwithChetan123/SwiftNoteApp.git
```
2. Open in Android Studio
3. Run on emulator or physical device (API 26+)
 
---
 
## Permissions Required
- `SCHEDULE_EXACT_ALARM` — for exact reminder notifications
- `POST_NOTIFICATIONS` — for showing notifications (Android 13+)
