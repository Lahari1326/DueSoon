# DueSoon - Test Plan

## 1. Testing Objectives
The purpose of testing is to verify that DueSoon correctly
manages tasks, performs sorting and scheduling operations,
handles invalid inputs, and preserves task information
between application sessions.

Testing focuses on:

- Correctness of task management operations.
- Correctness of data structures and algorithms.
- Input validation and error handling.
- Task status transitions.
- File persistence.
- CLI and GUI functionality.
- Edge cases and boundary conditions.

## 2. Testing Environment
- Programming Language: Java
- Java Version: 17
- Build Tool: Maven
- Testing Framework: JUnit
- Graphical Interface: Java Swing
- Storage Format: CSV
- Development Environment: Visual Studio Code

## 3. Testing Approach

DueSoon uses the following testing approaches:

### Unit Testing

Individual classes and methods are tested independently.

The primary classes selected for unit testing are:

- Task
- TaskManager
- TaskSorter
- TaskScheduler
- FileManager

### Integration Testing

Integration testing verifies that different components
work together correctly.

Examples include:

- TaskManager and TaskSorter.
- TaskManager and TaskScheduler.
- TaskManager and FileManager.
- CLI and core application modules.
- GUI and core application modules.

### Manual Testing

Manual testing verifies user interaction through the
CLI and GUI.

This includes navigation, input forms, task operations,
dashboard updates, and error messages.

## 4. Synthetic Test Data

The following synthetic tasks can be used to test
DueSoon without requiring personal information.

| ID | Title | Priority | Duration | Important | Urgent | Status |
|----|-------|----------|----------|-----------|--------|--------|
| 1 | Calculus Homework | HIGH | 60 | Yes | Yes | NOT_STARTED |
| 2 | Biology Lab Report | HIGH | 90 | Yes | No | NOT_STARTED |
| 3 | Internship Application | MEDIUM | 45 | Yes | No | IN_PROGRESS |
| 4 | Laundry | MEDIUM | 30 | No | Yes | NOT_STARTED |
| 5 | Essay Outline | LOW | 30 | No | No | NOT_STARTED |
| 6 | Programming Assignment | HIGH | 120 | Yes | Yes | DONE |

These tasks represent different priorities, durations,
statuses, and Eisenhower Matrix categories.

Additional test records should include missing deadlines,
overdue deadlines, duplicate IDs, and multiple tags.

## 5. Task Management Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| TM01 | Add a valid task | Task is successfully added |
| TM02 | Add multiple tasks | All valid tasks are stored |
| TM03 | Add a duplicate ID | Duplicate task is rejected |
| TM04 | Search for an existing ID | Correct task is returned |
| TM05 | Search for a nonexistent ID | No task is returned |
| TM06 | Update an existing task | Task attributes are updated |
| TM07 | Update a nonexistent task | Operation fails safely |
| TM08 | Delete an existing task | Task is removed |
| TM09 | Delete a nonexistent task | Operation fails safely |
| TM10 | Clear all tasks | Task collection becomes empty |
| TM11 | Retrieve all tasks | All stored tasks are returned |
| TM12 | Modify the returned list structure | Original list structure remains unchanged |

## 6. Input Validation Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| IV01 | Empty task title | Input is rejected |
| IV02 | Invalid menu selection | Error message is displayed |
| IV03 | Text instead of an integer | User is prompted again |
| IV04 | Negative duration | Input is rejected |
| IV05 | Invalid date format | Error message is displayed |
| IV06 | Missing optional deadline | Task is accepted |
| IV07 | Invalid priority | Input is rejected |
| IV08 | Invalid yes/no response | User is prompted again |
| IV09 | Empty tag | Input is rejected or ignored |
| IV10 | Invalid date range | User is prompted to correct the range |

## 7. Task Status Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| ST01 | Create a new task | Status is NOT_STARTED |
| ST02 | Start a task | Status becomes IN_PROGRESS |
| ST03 | Start a task | Start date is recorded |
| ST04 | Complete a task | Status becomes DONE |
| ST05 | Complete a task | End date is recorded |
| ST06 | Reopen a completed task | Status becomes NOT_STARTED |
| ST07 | Reopen a completed task | Completion date is cleared |
| ST08 | Start a completed task through the UI | Operation is prevented |
| ST09 | Complete an already completed task through the UI | Operation is prevented |

## 8. Searching and Filtering Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| SF01 | Search by exact title | Matching tasks are returned |
| SF02 | Search by partial title | Matching tasks are returned |
| SF03 | Search by description | Matching tasks are returned |
| SF04 | Search for an unknown keyword | Empty result is returned |
| SF05 | Filter by HIGH priority | Only HIGH priority tasks appear |
| SF06 | Filter by DONE status | Only completed tasks appear |
| SF07 | Filter by tag | Only matching tasks appear |
| SF08 | Filter by date range | Tasks within the range appear |
| SF09 | Filter overdue tasks | Unfinished overdue tasks appear |
| SF10 | Filter an empty task collection | Empty result is returned |

## 9. Merge Sort Tests

TaskSorter uses Merge Sort to organize tasks.

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| MS01 | Sort by priority | HIGH, MEDIUM, LOW order |
| MS02 | Sort by deadline | Earliest deadline appears first |
| MS03 | Sort by title | Alphabetical order |
| MS04 | Sort tasks without deadlines | Missing deadlines appear last |
| MS05 | Sort an empty list | Empty list is returned |
| MS06 | Sort a single task | Same task is returned |
| MS07 | Sort tasks with equal priorities | All tasks remain present |
| MS08 | Sort an already sorted list | Correct order is maintained |
| MS09 | Sort a reverse-ordered list | Correct order is produced |
| MS10 | Check original list after sorting | Original order remains unchanged |

## 10. PriorityQueue Tests

TaskScheduler uses a PriorityQueue to recommend
unfinished tasks.

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| PQ01 | Tasks with different priorities | Highest priority is recommended |
| PQ02 | Tasks with equal priorities | Earliest deadline is recommended |
| PQ03 | Equal priority and deadline | Smaller task ID is recommended |
| PQ04 | Completed task with HIGH priority | Completed task is excluded |
| PQ05 | Empty task collection | No recommendation is returned |
| PQ06 | All tasks completed | No recommendation is returned |
| PQ07 | Generate recommended task order | Tasks appear in comparator order |
| PQ08 | Equal-priority tasks with missing deadlines | Tasks with deadlines appear first |

## 11. Greedy Available-Time Planner Tests

The greedy planner selects unfinished tasks that fit
within the available time.

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| GP01 | Available time is 120 minutes | Selected duration does not exceed 120 |
| GP02 | Task duration equals available time | Task is selected |
| GP03 | Task duration exceeds available time | Task is skipped |
| GP04 | Multiple tasks fit | Multiple tasks are selected |
| GP05 | No tasks fit | Empty plan is returned |
| GP06 | Completed tasks are present | Completed tasks are excluded |
| GP07 | Empty task collection | Empty plan is returned |
| GP08 | Negative available time entered through UI | Input is rejected |
| GP09 | Non-numeric available time | Input is rejected |
| GP10 | Greedy plan leaves unused time | Remaining time is calculated correctly |

### Example Test

Available time: 120 minutes.

Assume the following tasks are processed in recommendation order:

| Task | Priority | Duration | Expected Decision |
|------|----------|----------|-------------------|
| Calculus Homework | HIGH | 60 | Select |
| Biology Lab Report | HIGH | 90 | Skip |
| Internship Application | MEDIUM | 45 | Select |
| Laundry | MEDIUM | 30 | Skip |
| Essay Outline | LOW | 30 | Skip |

Expected planned duration: 105 minutes.

Expected remaining duration: 15 minutes.

This example also demonstrates that the greedy algorithm
does not necessarily maximize time utilization.

## 12. Eisenhower Matrix Tests

| Test ID | Important | Urgent | Expected Quadrant |
|---------|-----------|--------|-------------------|
| EM01 | Yes | Yes | Do First |
| EM02 | Yes | No | Schedule |
| EM03 | No | Yes | Delegate |
| EM04 | No | No | Eliminate |
| EM05 | Completed task | Any value | Excluded |

## 13. Dashboard Statistics Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| DS01 | Empty task collection | All counts are zero |
| DS02 | Add a task | Total and pending counts increase |
| DS03 | Start a task | In-progress percentage updates |
| DS04 | Complete a task | Completed count increases |
| DS05 | Reopen a task | Pending count increases |
| DS06 | Delete a task | Total count decreases |
| DS07 | Add an unfinished overdue task | Overdue count increases |
| DS08 | Complete an overdue task | Task is excluded from overdue count |
| DS09 | Empty task collection | Percentages do not cause division by zero |

## 14. FileManager Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| FM01 | Save valid tasks | CSV file is created |
| FM02 | Load saved tasks | Task information is restored |
| FM03 | Load a missing file | Returns zero without crashing |
| FM04 | Save and load multiple tags | Tags are preserved |
| FM05 | Save and load missing dates | Missing dates remain unset |
| FM06 | Save title containing commas | Title is restored correctly |
| FM07 | Save description containing quotation marks | Description is restored correctly |
| FM08 | Load malformed numeric or date fields | Invalid records are skipped |
| FM09 | Load duplicate task IDs | Duplicate records are rejected |
| FM10 | Save an empty collection | CSV contains only the header |
| FM11 | Save and reload task statuses | Status values are preserved |
| FM12 | Save and reload task durations | Duration values are preserved |

## 15. CLI Integration Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| CL01 | Launch CLI | Main menu appears |
| CL02 | Add a task | Task appears in the task list |
| CL03 | Search for a task | Matching task appears |
| CL04 | Update a task | Updated information appears |
| CL05 | Delete a task | Task is removed |
| CL06 | Start and complete a task | Status changes correctly |
| CL07 | Display dashboard | Statistics appear |
| CL08 | Display Eisenhower Matrix | Correct categories appear |
| CL09 | Sort tasks | Correctly ordered tasks appear |
| CL10 | Request recommendations | Unfinished tasks appear in order |
| CL11 | Use available-time planner | A valid plan is displayed |
| CL12 | Save and exit | Tasks are written to CSV |
| CL13 | Restart CLI | Saved tasks are restored |

## 16. GUI Integration Tests

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| GU01 | Launch GUI | Overview page appears |
| GU02 | Open My Tasks | Task management page appears |
| GU03 | Open Planning Intelligence | Planning tools appear |
| GU04 | Add a task | New task card appears |
| GU05 | Edit a task | Updated task information appears |
| GU06 | Delete a task | Task card is removed |
| GU07 | Start a task | Status becomes IN_PROGRESS |
| GU08 | Complete a task | Status becomes DONE |
| GU09 | Reopen a task | Status becomes NOT_STARTED |
| GU10 | Search by title | Matching task cards appear |
| GU11 | Filter tasks | Matching task cards appear |
| GU12 | Sort tasks | Task cards appear in the correct order |
| GU13 | Enter available time | Recommended plan appears |
| GU14 | View Eisenhower Matrix | Tasks appear in appropriate quadrants |
| GU15 | View Overview after modifying tasks | Statistics reflect the changes |
| GU16 | Close and reopen GUI | Saved tasks are restored |
| GU17 | Add multiple tasks | Workspace remains scrollable |

## 17. Cross-Interface Persistence Tests

Both interfaces use the same tasks.csv file when
launched from the same working directory.

| Test ID | Test Case | Expected Result |
|---------|-----------|-----------------|
| CI01 | Create a task in CLI and exit | Task appears when GUI opens |
| CI02 | Create a task in GUI and close | Task appears when CLI opens |
| CI03 | Complete a task in GUI | Updated status appears in CLI |
| CI04 | Delete a task in CLI and exit | Deleted task does not appear in GUI |

The CLI and GUI should be tested sequentially rather than
running both interfaces simultaneously.

## 18. Edge Cases

The following boundary conditions are included in the
testing scope:

- Empty task collection.
- Single task.
- Duplicate task IDs.
- Missing deadlines.
- Overdue tasks.
- Completed tasks.
- Equal priorities.
- Equal deadlines.
- Zero estimated duration.
- Invalid date formats.
- Negative numeric inputs.
- Missing CSV file.
- Invalid CSV records.
- Tasks containing multiple tags.
- Titles containing commas and quotation marks.
- Available time smaller than every task duration.

## 19. Running Automated Tests

From the root project directory, execute:

```bash
mvn test
```

To compile and package the application:

```bash
mvn package
```

To launch the CLI:

```bash
java -cp target/classes edu.cpp.cs2400.starter.Main cli
```

To launch the GUI:

```bash
java -cp target/classes edu.cpp.cs2400.starter.Main gui
```

## 20. Manual Testing Results

The following results reflect functionality observed
during development.

| Feature | Result |
|---------|--------|
| CLI task creation | Passed |
| CLI task display | Passed |
| CLI title searching | Passed |
| CLI status transitions | Passed |
| CLI Eisenhower Matrix | Passed |
| CLI dashboard statistics | Passed |
| GUI navigation | Passed |
| GUI task creation and display | Passed |
| GUI dashboard statistics | Passed |
| GUI start, complete, and reopen | Passed |
| GUI PriorityQueue recommendation | Passed for observed cases |
| GUI Eisenhower Matrix | Passed for observed cases |
| GUI greedy available-time planner | Passed for observed cases |
| CLI-to-GUI task loading | Passed for observed case |
| GUI automatic saving | Requires final verification |
| GUI editing, deletion, and sorting | Requires final verification |
| Comprehensive automated tests | Pending final execution |

These results do not imply that every test case listed
in this document has been executed.

## 21. Acceptance Criteria

DueSoon is considered ready for final submission when:

- The project compiles successfully.
- Required automated tests pass.
- Core task management operations work correctly.
- Merge Sort produces the expected ordering.
- PriorityQueue recommendations follow the defined comparator.
- Greedy plans do not exceed the available time.
- Completed tasks are excluded from recommendations.
- Invalid user inputs are handled appropriately.
- Task information is preserved between sessions.
- Both interfaces launch successfully.
- The README contains accurate setup instructions.
- The project runs successfully from a clean repository clone.

## 22. Known Testing Limitations

- Testing focuses on typical student-sized task collections.
- Large-scale performance benchmarking has not been completed.
- Concurrent application sessions are not supported.
- Automated graphical interface testing is outside the
  current project scope.
- The greedy planner is tested for correctness according
  to its selection rules, not global optimality.

## 23. Conclusion

Testing verifies the correctness of DueSoon's task management,
sorting, scheduling, and persistence components.

Unit tests focus on individual data structures and algorithms,
while integration and manual tests verify that the application
components work together.

The test plan provides a structured approach for identifying
errors and validating the application's expected behavior.