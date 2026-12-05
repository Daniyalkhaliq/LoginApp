# LoginApp – Android Studio

## Introduction
LoginApp is an Android application developed using Java and XML in Android Studio. It provides user authentication screens and a task management system with different navigation and menu features.

## Technologies Used
- Java
- XML
- Android Studio
- Android SDK
- Material Design Components

## Application Features

### Authentication
- Splash Screen
- Login Screen
- Registration Screen
- Forgot Password
- Reset Password
- Profile Screen

### Task Management
- Display tasks using ListView.
- Custom ArrayAdapter to display task information.
- Add new tasks.
- Edit existing tasks.
- Delete tasks.
- Mark tasks as completed.
- View task details.

### Menus and Navigation
- Options Menu
- Context Menu
- Popup Menu
- Tab Navigation
- Navigation Drawer

## Data Source
The application uses an ArrayList as an internal data source to store task information.

Each task contains:
- Task Title
- Task Description
- Task Status

The task information is displayed through a custom ArrayAdapter.

## Navigation Flow
1. The application starts with the Splash Screen.
2. The user can log in or register.
3. After login, the Landing Screen is displayed.
4. The user can open the Profile or Tasks screen.
5. The Tasks screen provides task management features.
6. The Navigation Drawer provides access to Home, My Tasks, Profile and Logout.

## Project Structure
- `MainActivity.java` – Login functionality
- `RegisterActivity.java` – Registration
- `LandingActivity.java` – Main dashboard
- `ProfileActivity.java` – Profile screen
- `Task.java` – Task data model
- `TaskAdapter.java` – Custom adapter
- `TasksActivity.java` – Task management and navigation

## Conclusion
LoginApp demonstrates Android application development using Java and XML. It implements custom adapters, an internal data source, menus, tab navigation, a navigation drawer and task management operations.
