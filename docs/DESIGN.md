# DueSoon - System Design
## 1. Project Overview
DueSoon is a task management and productivity application designed
primarily for college students.

Traditional to-do lists allow users to record tasks but do not
necessarily help them decide which task to work on first.

DueSoon addresses this problem by combining task management,
prioritization, scheduling, progress tracking, and data persistence
using data structures and algorithms.

The application provides both a Command Line Interface (CLI)
and a Java Swing Graphical User Interface (GUI).

## 2. Design Objectives
- Organize academic and personal tasks.
- Allow users to manage tasks efficiently.
- Recommend tasks based on priority and deadlines.
- Help users plan their available time.
- Track task completion and progress.
- Preserve task information between application sessions.
- Separate the user interface from the underlying algorithms.
- Make the application modular and maintainable.

## 3. System Architecture
DueSoon follows a modular architecture in which each class
has a separate responsibility.

```text
                       Main.java
                           |
              +------------+------------+
              |                         |
         CLI_final.java              GUI.java
              |                         |
              +------------+------------+
                           |
                    Application Logic
                           |
       +-----------+-------+-------+-----------+
       |           |               |           |
  TaskManager  TaskSorter    TaskScheduler  FileManager
       |           |               |           |
  LinkedList   Merge Sort     PriorityQueue  tasks.csv
    <Task>                    Greedy Planner
       |
    Task.java
```

Both interfaces interact with the same types of core modules.
Each running application maintains its own TaskManager instance.

This separation allows changes to the user interface without
requiring changes to the underlying algorithms.

## 4. Main Components

| Class | Responsibility |
|-------|----------------|
| Main.java | Application entry point and interface selection |
| Task.java | Represents an individual task |
| TaskManager.java | Stores, manages, searches, and filters tasks |
| TaskSorter.java | Sorts tasks using Merge Sort |
| TaskScheduler.java | Recommends tasks and plans available time |
| FileManager.java | Saves and loads tasks using CSV files |
| CLI_final.java | Provides terminal-based user interaction |
| GUI.java | Provides graphical user interaction using Java Swing |
| Priority.java | Defines valid task priorities |
| Status.java | Defines valid task statuses |
| DateType.java | Defines date categories used for filtering |

## 5. Task Model

Each task contains twelve attributes.

| Attribute | Data Type | Purpose |
|-----------|-----------|---------|
| ID | int | Unique task identifier |
| Title | String | Name of the task |
| Description | String | Additional task information |
| Status | Status | Current task progress |
| Priority | Priority | Task priority level |
| Start Date | LocalDate | Date the task was started |
| End Date | LocalDate | Date the task was completed |
| Due Date | LocalDate | Task deadline |
| Estimated Duration | int | Estimated completion time in minutes |
| Important | boolean | Whether the task is important |
| Urgent | boolean | Whether the task is urgent |
| Tags | Collection of Strings | Task categorization |

Task IDs are assigned automatically by the user interfaces.

When a task is created, its initial status is NOT_STARTED.
Start and end dates are initially unset.

## 6. Data Structures

### 6.1 LinkedList

TaskManager uses a LinkedList<Task> as its primary
data structure for storing tasks.

A LinkedList was selected because the number of tasks changes
throughout the application's execution.

It supports dynamic insertion, deletion, and sequential traversal.

Advantages:

- Dynamic collection size.
- Constant-time insertion at the end of the list itself.
- Straightforward traversal for searching and filtering.
- Convenient storage of Task objects.

Limitations:

- Searching for a particular task requires linear traversal.
- Random access is inefficient.
- Duplicate-ID validation increases the cost of adding tasks.

### 6.2 PriorityQueue

TaskScheduler uses a PriorityQueue<Task> to organize unfinished
tasks according to their priority and deadlines.

The recommendation order is determined by:

1. Higher priority.
2. Earlier due date.
3. Smaller task ID when the previous conditions are equal.

Tasks without deadlines are placed after tasks with deadlines
within the same priority level.

Completed tasks are excluded from the recommendation queue.

Advantages:

- Efficient retrieval of the highest-ranked task.
- Efficient insertion and removal using a heap.
- Supports multiple task-ranking conditions through a Comparator.

Limitations:

- Requires additional memory.
- The queue is constructed when recommendations are requested.
- Does not provide constant-time lookup by task ID.

### 6.3 Enums

Enums are used to restrict task attributes to valid values.

Priority:

- LOW
- MEDIUM
- HIGH

Status:

- NOT_STARTED
- IN_PROGRESS
- DONE

DateType:

- START_DATE
- END_DATE
- DUE_DATE

Enums improve readability and prevent unsupported values
from being assigned through normal application operations.

## 7. Algorithms

### 7.1 Linear Search

TaskManager uses linear search to locate tasks by ID,
title, and description.

The task collection is traversed until the required task
or matching tasks are found.

Filtering operations similarly traverse the collection
and return tasks that satisfy the selected conditions.

### 7.2 Merge Sort

TaskSorter uses Merge Sort to organize tasks.

The application supports sorting by:

- Priority: HIGH to LOW.
- Due date: earliest deadline first.
- Title: alphabetical order.

Tasks without deadlines appear last when sorting by due date.

Merge Sort was selected because it provides predictable
O(n log n) worst-case time complexity.

The original task collection is preserved when producing
a sorted result.

### 7.3 Task Recommendation

TaskScheduler constructs a PriorityQueue containing
unfinished tasks.

The highest-ranked task is retrieved from the queue
and returned as the recommended next task.

The scheduler can also retrieve all unfinished tasks
in their recommended order.

### 7.4 Greedy Available-Time Planner

The available-time planner recommends tasks that fit
within a user's available time.

Algorithm:

1. Receive the available time in minutes.
2. Construct a PriorityQueue of unfinished tasks.
3. Retrieve tasks in recommendation order.
4. Check whether the current task fits within the remaining time.
5. If it fits, add it to the plan.
6. Subtract its estimated duration from the remaining time.
7. Otherwise, skip the task.
8. Continue until the queue is empty.

Example:

Available time: 120 minutes

| Task | Priority | Duration | Decision |
|------|----------|----------|----------|
| Statistics Homework | HIGH | 60 min | Selected |
| Biology Lab | HIGH | 90 min | Skipped |
| Programming Assignment | MEDIUM | 45 min | Selected |
| Organize Notes | LOW | 30 min | Skipped |

Total planned time: 105 minutes

Remaining time: 15 minutes

The greedy approach is simple and efficient but does not
guarantee an optimal combination of tasks.

## 8. Eisenhower Matrix

DueSoon categorizes unfinished tasks according to their
importance and urgency.

| Quadrant | Important | Urgent |
|----------|-----------|--------|
| Do First | Yes | Yes |
| Schedule | Yes | No |
| Delegate | No | Yes |
| Eliminate | No | No |

TaskManager traverses the task collection and identifies
tasks that satisfy each quadrant's conditions.

Completed tasks are excluded from the matrix.

This feature helps users distinguish important tasks
from tasks that merely appear urgent.

## 9. Dashboard Statistics

TaskManager calculates statistics from the task collection.

The dashboard displays:

- Total tasks.
- Pending tasks.
- Completed tasks.
- Overdue tasks.
- Completion percentage.
- In-progress percentage.
- Not-started percentage.

The GUI represents these statistics using cards and
progress bars.

The CLI displays the same information as formatted text.

## 10. Data Persistence

FileManager stores task information in a local CSV file
named tasks.csv.

The CSV file contains all twelve task attributes.

```text
id,title,description,status,priority,startDate,endDate,dueDate,estimatedDuration,important,urgent,tags
```

Dates are represented using the YYYY-MM-DD format.

Missing dates are represented by empty fields.

Multiple tags are separated using semicolons.

Titles and descriptions containing commas or quotation
marks are escaped before being written to the file.

FileManager handles missing files and skips records that
cannot be parsed or added to TaskManager.

Both interfaces use the same CSV file when launched
from the same working directory.

The CLI saves tasks during normal application exit.
The GUI saves task modifications and also saves when
the application closes normally.

## 11. User Interfaces

### 11.1 Command Line Interface

The CLI provides a numbered menu for interacting
with DueSoon.

It supports task management, searching, filtering,
sorting, recommendations, scheduling, statistics,
and data persistence.

Input validation is used to handle invalid numbers,
dates, priorities, and menu selections.

### 11.2 Graphical User Interface

The GUI is implemented using Java Swing.

The interface contains three main pages.

#### Overview

- Task statistics.
- Progress bars.
- Recommended next task.

#### My Tasks

- Add and display tasks.
- Edit and delete tasks.
- Start, complete, and reopen tasks.
- Search, filter, and sort tasks.

#### Planning Intelligence

- Available-time planner.
- Eisenhower Matrix.
- Recommended task order.

The GUI uses the existing TaskManager, TaskSorter,
TaskScheduler, and FileManager classes rather than
implementing separate versions of the algorithms.

## 12. Example Application Workflow

```text
User creates a task
        |
CLI or GUI collects task information
        |
Task object is created
        |
TaskManager validates and stores the task
        |
Task becomes available for:
    - Searching
    - Filtering
    - Sorting
    - Recommendations
    - Time planning
    - Dashboard statistics
        |
FileManager saves task information
        |
Tasks are loaded during the next session
```

## 13. Design Trade-offs

### LinkedList instead of HashMap

LinkedList provides a straightforward implementation
for dynamic task storage and sequential operations.

However, finding tasks by ID requires O(n) time.

A HashMap could improve lookup efficiency but would
introduce additional storage and synchronization
requirements if used alongside the list.

### Greedy algorithm instead of dynamic programming

The greedy algorithm prioritizes highly ranked tasks
that fit within the available time.

It is easier to implement and understand than a
dynamic programming solution.

However, it may leave unused time even when a different
combination of tasks could fit more efficiently.

### CSV instead of a database

CSV provides simple and readable local storage without
requiring external software.

However, it is not designed for concurrent access,
large-scale storage, or cloud synchronization.

### Java Swing instead of React

Java Swing allows the GUI to interact directly with
the Java classes.

This avoids the need for a separate backend API,
frontend framework, and network communication.

The trade-off is that advanced visual styling requires
additional effort.

## 14. Known Limitations

- Linear task lookup.
- Quadratic worst-case loading time due to duplicate-ID checks.
- Greedy planning does not guarantee an optimal solution.
- Local CSV storage only.
- Concurrent application instances are not supported.
- CSV persistence replaces embedded newlines with spaces.
- Semicolons are reserved as tag separators.
- Some advanced CLI filters are unavailable in the GUI.

## 15. Future Improvements

- HashMap-based task lookup.
- Dynamic programming-based scheduling.
- Calendar integration.
- Dedicated focus spaces.
- Personalized workspaces.
- Deadline notifications.
- Cloud-based storage.
- Improved graphical interface.

These features were considered during project planning
but were excluded from the current scope to prioritize
the core data structures and algorithms.

## 16. Conclusion

DueSoon demonstrates how data structures and algorithms
can be applied to a practical student productivity problem.

The modular design separates task storage, sorting,
scheduling, persistence, and user interaction.

This makes the application easier to understand,
maintain, test, and extend.

