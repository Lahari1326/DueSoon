# DueSoon
### Know what to do. When to do.

DueSoon is a Java-based task management and productivity application
developed for the CS 2400 final project developed by Lahari (me), Andre, and Jaden. 

DueSoon helps students organize their academic and personal tasks,
prioritize deadlines, track progress, and plan their available time
using data structures and algorithms.

## Team Members
- Lahari 
- Andre
- Jaden

## Features
### Task Management
- Create, view, update, and delete tasks.
- Automatically assign unique task IDs.
- Assign priorities, deadlines, descriptions, and tags.
- Set estimated task durations.
- Mark tasks as important or urgent.
- Start, complete, and reopen tasks.
- Search tasks by ID, title, or description.
- Filter tasks by status, priority, dates, and tags.
- Identify overdue tasks.

### Sorting and Scheduling

- Sort tasks by priority using Merge Sort.
- Sort tasks by due date using Merge Sort.
- Sort tasks alphabetically using Merge Sort.
- Recommend the next task using a PriorityQueue.
- Generate a recommended order for unfinished tasks.
- Plan tasks within available time using a greedy algorithm.

### Productivity and Planning

- Eisenhower Matrix:
  - Do First - Important, Urgent
  - Schedule - Important, not Urgent
  - Delegate - Not Important, Urgent
  - Eliminate - Not Important, Not Urgent
- Dashboard statistics.
- Task completion and progress tracking.
- Available-time planning.

### Data Persistence
- Save tasks to a local CSV file.
- Load previously saved tasks.
- Preserve task IDs, attributes, and tags.
- Handle missing files and invalid records.

### User Interfaces
DueSoon provides two interfaces:
- CLI
- GUI
Both interfaces use the same core Java classes and algorithms.

## Data Structures and Algorithms
| Structure or Algorithm | Purpose |
|------------------------|---------|
| LinkedList | Store and manage tasks |
| Linear Search | Find tasks by ID, title, and description |
| Merge Sort | Sort tasks by priority, deadline, and title |
| PriorityQueue | Recommend and prioritize unfinished tasks |
| Greedy Algorithm | Select tasks within available time |
| List Traversal | Filtering, statistics, and task categorization |

Java enums are used to represent valid task priorities, statuses,
and date types.

## Project Structure
```text
DueSoon/
├── src/
│   ├── main/
│   │   └── java/edu/cpp/cs2400/starter/
│   │       ├── Main.java
│   │       ├── Task.java
│   │       ├── TaskManager.java
│   │       ├── TaskSorter.java
│   │       ├── TaskScheduler.java
│   │       ├── FileManager.java
│   │       ├── CLI_final.java
│   │       ├── GUI.java
│   │       ├── Priority.java
│   │       ├── Status.java
│   │       └── DateType.java
│   └── test/
├── docs/
│   ├── DESIGN.md
│   ├── COMPLEXITY.md
│   └── TEST_PLAN.md
├── pom.xml
├── .gitignore
└── README.md
```

## Requirements
- Java Development Kit (JDK) 17 or later
- Apache Maven for building and automated testing
- Git for cloning the repository

No additional frontend frameworks or external databases are required.

## Setup

Clone the repository:

```bash
git clone https://github.com/Lahari1326/DueSoon.git
cd DueSoon
```
## Compilation
### Using Maven

```bash
mvn compile
```

### Using PowerShell

```powershell
$files = Get-ChildItem -Path src/main/java -Recurse -Filter *.java
javac --release 17 -d target/classes $files.FullName
```

## Running DueSoon
### CLI
```bash
java -cp target/classes edu.cpp.cs2400.starter.Main cli
```

### GUI
```bash
java -cp target/classes edu.cpp.cs2400.starter.Main gui
```

## CLI Usage
The CLI provides a menu with the following options:

```text
1. Add your task(s)
2. See all your tasks
3. Search your task(s)
4. Update current task(s)
5. Delete task(s)
6. Start task(s)
7. Check off task(s)
8. Reopen task(s)
9. Filter task(s)
10. View the Eisenhower Matrix
11. Dashboard Stats
12. Clear all tasks
13. Sort Tasks
14. Recommended Tasks
15. Available-Time Planner
0. Save and Exit DueSoon
```

## GUI Usage

The graphical interface contains three main pages.

### Overview

Displays total, pending, completed, and overdue tasks,
along with progress bars and the recommended next task.

### My Tasks

Allows users to create, view, edit, delete, search, filter,
sort, and manage the status of tasks.

### Planning Intelligence

Provides an Eisenhower Matrix, recommended task order,
and an available-time planner.

## Data Storage

DueSoon stores task information in a local file named `tasks.csv`.

The file contains the following columns:

```text
id,title,description,status,priority,startDate,endDate,dueDate,estimatedDuration,important,urgent,tags
```

The CLI saves tasks when the user exits normally.
The GUI automatically saves task modifications and also saves
when the application closes normally.

Both interfaces use the same CSV file when launched from the
same working directory.

Users should avoid running both interfaces simultaneously,
as separate instances may overwrite each other's saved changes.

## Testing

Run the automated tests using:

```bash
mvn test
```

Build the project using:

```bash
mvn package
```

Manual testing includes task creation, searching, filtering,
status transitions, sorting, scheduling, GUI navigation,
and CSV persistence.

Additional testing information is provided in
`docs/TEST_PLAN.md`.

## Known Limitations

- Finding a task by ID requires linear traversal.
- Loading tasks may require quadratic time because duplicate
  IDs are checked before insertion.
- The greedy planner does not guarantee an optimal combination
  of tasks.
- Data is stored locally rather than in a cloud database.
- Concurrent CLI and GUI sessions are not supported.
- Some advanced CLI filtering options are unavailable in the GUI.
- The GUI prioritizes functionality over advanced visual styling.

## Future Improvements

- HashMap-based task lookup.
- Dynamic programming-based task scheduling.
- Dedicated focus spaces.
- Personalized workspaces.
- Automated deadline notifications.
- Cloud synchronization.
- Further GUI improvements.

## Team Contributions

### Lahari Gudimella
- Project concept and feature planning.
- Task model
- LinkedList-based TaskManager.
- Task searching and filtering.
- Eisenhower Matrix and dashboard statistics.
- CLI and Java Swing GUI.
- Integration of project components.

### Andre

- TaskSorter implementation.
- Merge Sort.
- TaskScheduler implementation.
- PriorityQueue-based recommendations.
- Greedy available-time planner.

### Jaden

- FileManager implementation.
- CSV saving and loading.
- Final project presentation.

## Responsible Tool Usage
ChatGPT was used as a learning and development aid for
understanding Java Swing, integrating modules,
and assisting with project documentation. Other than that, most of the code was based on our own experiences. The GUI knowledge came from my previous experience in JAVA when I coded a banking system for a course.

The project includes original team contributions. Team members reviewed and manually tested
portions of the implementation during development.

Java's standard libraries were used for collections,
date handling, file operations, and graphical components.

