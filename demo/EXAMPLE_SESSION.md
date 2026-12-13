# DueSoon - Reproducible Example Session
## 1. Setup

Clone the repository:
```bash
git clone https://github.com/Lahari1326/DueSoon.git
cd DueSoon
```

Compile the application:
```bash
mvn compile
```

## 2. Load Synthetic Sample Data

Copy the sample dataset into the application's working directory.

For Windows PowerShell:

```powershell
Copy-Item data/sample_tasks.csv tasks.csv
```

For Linux or macOS:

```bash
cp data/sample_tasks.csv tasks.csv
```

Warning: This replaces the existing tasks.csv file.
Back up existing task data before running this command.

## 3. Launch the CLI

```bash
java -cp target/classes edu.cpp.cs2400.starter.Main cli
```

Select option 2 to display the sample tasks.

Expected result: Eight tasks are displayed.

## 4. Dashboard Statistics

Select option 11.

Expected results:

| Statistic | Expected Value |
|-----------|----------------|
| Total Tasks | 8 |
| Completed Tasks | 1 |
| Pending Tasks | 7 |
| Completion Percentage | 12.5% |
| In Progress Percentage | 12.5% |
| Not Started Percentage | 75% |

The overdue task count depends on the current date.

## 5. Sorting

Select option 13 and choose sorting by priority.

Expected order of priority groups:

HIGH -> MEDIUM -> LOW

Tasks can also be sorted by deadline and title.

## 6. Task Recommendations

Select option 14 and request the next recommended task.

Expected recommendation:

Calculus Homework

Priority: HIGH
Duration: 60 minutes
Due Date: 2026-12-15

Completed tasks are excluded from recommendations.

## 7. Available-Time Planner

Select option 15.

Enter 120 minutes as the available time.

Expected selected tasks:

| Task | Duration |
|------|----------|
| Calculus Homework | 60 minutes |
| Review Lecture Notes | 40 minutes |
| Read Chapters 3, 4 | 20 minutes |

Expected planned time: 120 minutes.
Expected remaining time: 0 minutes.

The planner processes tasks according to priority,
deadline, and task ID.

## 8. Eisenhower Matrix

Select option 10.

Expected categories:

### Do First
- Calculus Homework
- Review Lecture Notes

### Schedule
- Biology Lab Report
- Internship Application

### Delegate
- Laundry

### Eliminate
- Essay Outline
- Read Chapters 3, 4

Completed tasks are excluded.

## 9. Data Persistence

Select option 0 to save and exit the CLI.

Launch the GUI:

```bash
java -cp target/classes edu.cpp.cs2400.starter.Main gui
```

The GUI should display the same saved tasks.

Users can explore the Overview, My Tasks, and
Planning Intelligence pages.

Close the GUI before reopening the CLI.

## 10. Application Demonstration

[Watch the DueSoon Demo](https://youtu.be/YKLDjXXbU38)

## 11. Expected Outcome

This example demonstrates:

- LinkedList-based task storage.
- Task searching and filtering.
- Merge Sort.
- PriorityQueue-based recommendations.
- Greedy available-time planning.
- Eisenhower Matrix.
- Dashboard statistics.
- CSV persistence.
- CLI and GUI integration.

The results listed above are expected outputs based on
the synthetic dataset and algorithm rules.