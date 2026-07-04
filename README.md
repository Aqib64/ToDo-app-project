# To-Do List App (Android · Kotlin · Room · MVVM)

A simple, fully-working To-Do List app with Create / Read / Update / Delete (CRUD)
functionality and local persistence, built using Kotlin and Jetpack components.

## Features

- ✅ Add, edit, and delete tasks
- ✅ Mark tasks as complete/incomplete (checkbox with strike-through styling)
- ✅ Data persists locally using **Room** (SQLite abstraction) — tasks survive app restarts
- ✅ Reactive UI powered by **ViewModel** + **LiveData** (UI auto-updates when data changes)
- ✅ Input validation (empty titles are rejected, max length enforced)
- ✅ "Undo" delete via Snackbar
- ✅ Empty-state message when there are no tasks

## Architecture (MVVM)

```
UI (Activities/Adapter)  <-- observes LiveData -->  ViewModel
                                                          |
                                                   Repository
                                                          |
                                                    Room Database (DAO)
```

| Layer | File(s) | Responsibility |
|---|---|---|
| **Entity** | `data/Task.kt` | Defines the `tasks` table schema |
| **DAO** | `data/TaskDao.kt` | SQL queries for CRUD operations (`@Insert`, `@Update`, `@Delete`, `@Query`) |
| **Database** | `data/TaskDatabase.kt` | Singleton Room database instance |
| **Repository** | `data/TaskRepository.kt` | Single source of truth; abstracts the DAO away from the ViewModel |
| **ViewModel** | `ui/TaskViewModel.kt` | Holds UI state as `LiveData`, launches DB writes on `viewModelScope` (coroutines) |
| **UI** | `ui/MainActivity.kt`, `ui/AddEditTaskActivity.kt`, `adapter/TaskAdapter.kt` | Displays the list, handles add/edit/delete/toggle interactions |

This separation means the UI never talks to the database directly, and the app
survives configuration changes (like screen rotation) without losing state,
because the ViewModel outlives the Activity lifecycle.

## Tech Stack

- **Language:** Kotlin
- **Persistence:** Room (SQLite)
- **Architecture Components:** ViewModel, LiveData, ViewBinding
- **Concurrency:** Kotlin Coroutines (`viewModelScope.launch`) for non-blocking DB writes
- **UI:** RecyclerView + DiffUtil (`ListAdapter`), Material Components (CardView, TextInputLayout, Snackbar, FAB)

## Project Structure

```
app/src/main/java/com/example/todoapp/
├── data/
│   ├── Task.kt              # Room entity
│   ├── TaskDao.kt            # Data Access Object (CRUD queries)
│   ├── TaskDatabase.kt       # Room database singleton
│   └── TaskRepository.kt     # Repository layer
├── ui/
│   ├── MainActivity.kt           # Task list screen
│   ├── AddEditTaskActivity.kt    # Add/Edit form with validation
│   ├── TaskViewModel.kt          # ViewModel exposing LiveData
│   └── TaskViewModelFactory.kt   # Factory to inject Repository into ViewModel
└── adapter/
    └── TaskAdapter.kt        # RecyclerView adapter (DiffUtil-based)
```

## How to Run

### Option A — Android Studio (recommended)

1. Install [Android Studio](https://developer.android.com/studio) (Hedgehog or newer).
2. Open Android Studio → **File > Open** → select the `todo-app` folder.
3. Let Gradle sync (it will download dependencies automatically the first time — needs internet).
4. Create/start an emulator: **Tools > Device Manager > Create Device** (any phone, API 26+ recommended).
5. Click the green **Run ▶** button, or `Shift + F10`.

The app will build and launch on the emulator automatically.

### Option B — Command line

```bash
# From the project root
./gradlew assembleDebug
```

The generated APK will be at:
```
app/build/outputs/apk/debug/app-debug.apk
```

Install it on a running emulator or connected device with:
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

> **Note:** This project doesn't include the Gradle wrapper `.jar` binary (not
> text-friendly to hand-deliver as source). Android Studio will generate it
> automatically on first open, or you can run `gradle wrapper` once if you
> have Gradle installed locally.

## How CRUD Works, End to End

1. **Create:** `AddEditTaskActivity` validates input → calls `viewModel.addTask()` → `viewModelScope.launch` runs `repository.insert()` on a background thread via Room's coroutine support.
2. **Read:** `MainActivity` observes `viewModel.allTasks` (a `LiveData<List<Task>>` backed by a `@Query` in `TaskDao`). Any DB change automatically re-emits and updates the RecyclerView — no manual refresh needed.
3. **Update:** Tapping a task opens `AddEditTaskActivity` pre-filled with its data; saving calls `repository.update()`. Checking the checkbox calls `viewModel.toggleCompleted()`.
4. **Delete:** Tapping the delete icon calls `repository.delete()`; a Snackbar offers "Undo" (re-inserts the task).

## Possible Extensions (if you want to go further)

- Due dates + reminders (WorkManager/AlarmManager)
- Task categories/priority with filtering
- Swipe-to-delete gesture (`ItemTouchHelper`)
- Dark mode theming
- Unit tests for `TaskDao`/`TaskRepository` with an in-memory Room database

## Deliverables Checklist

- [x] GitHub repo with source code and this README
- [x] Instructions to run on an emulator (above) — or build the APK yourself with `./gradlew assembleDebug`
