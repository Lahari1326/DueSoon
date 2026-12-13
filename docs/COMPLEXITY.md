# DueSoon - Complexity Analysis

## 1. Introduction
This document analyzes the time and auxiliary space complexity
of the main data structures, algorithms, and operations
implemented in DueSoon.

Big-O notation is used to describe how the computational
cost increases as the number of tasks grows.

## 2. Input Size Definitions
- n = Total number of tasks.
- p = Number of unfinished tasks, where p <= n.
- k = Number of tasks matching a search or filter.
- t = Number of tags associated with a task.
- L = Length of a CSV record or text field.

Unless otherwise specified, the analysis describes
worst-case complexity and assumes that individual task
attributes have bounded sizes.

## 3. Overall Complexity Summary

| Component | Operation | Time | Auxiliary Space |
|-----------|-----------|------|-----------------|
| TaskManager | Add task | O(n) | O(1) |
| TaskManager | Search by ID | O(n) | O(1) |
| TaskManager | Update task | O(n) | O(1)* |
| TaskManager | Delete task | O(n) | O(1) |
| TaskManager | Get all tasks | O(n) | O(n) |
| TaskManager | Search by title | O(n) | O(k) |
| TaskManager | Search by description | O(n) | O(k) |
| TaskManager | Filter by status | O(n) | O(k) |
| TaskManager | Filter by priority | O(n) | O(k) |
| TaskManager | Filter by date range | O(n) | O(k) |
| TaskManager | Filter by tag | O(n × t) | O(k) |
| TaskManager | Start task | O(n) | O(1) |
| TaskManager | Complete task | O(n) | O(1) |
| TaskManager | Reopen task | O(n) | O(1) |
| TaskManager | Eisenhower Matrix | O(n) | O(k) |
| TaskManager | Dashboard statistics | O(n) | O(1) |
| TaskSorter | Sort by priority | O(n log n) | O(n) |
| TaskSorter | Sort by due date | O(n log n) | O(n) |
| TaskSorter | Sort by title | O(n log n) | O(n) |
| TaskScheduler | Build PriorityQueue | O(n + p log p) | O(p) |
| TaskScheduler | Recommend next task | O(n + p log p) | O(p) |
| TaskScheduler | Recommended task order | O(n + p log p) | O(p) |
| TaskScheduler | Available-time planner | O(n + p log p) | O(p) |
| FileManager | Save tasks | O(n) | O(n) |
| FileManager | Load tasks | O(n²) | O(n) |

*Excludes additional work and storage associated with
replacing variable-length task attributes such as tags.

The scheduler operations can also be expressed as
O(n log n) time and O(n) space in the worst case,
when every task is unfinished.

The FileManager estimates assume bounded record lengths
and an initially empty TaskManager.

## 4. TaskManager Complexity

### 4.1 LinkedList Storage

TaskManager uses a LinkedList<Task> to store tasks.

The LinkedList grows dynamically as tasks are added.

The total storage required for n tasks is O(n),
assuming bounded task attribute sizes.

### 4.2 Adding a Task

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

Before inserting a task, TaskManager checks whether
another task already has the same ID.

This requires traversing the LinkedList.

Although adding an element to the end of a Java LinkedList
takes O(1) time, duplicate-ID validation makes the
complete addTask operation O(n).

### 4.3 Searching for a Task

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

TaskManager performs a linear search to locate a task
with a matching ID.

Best case: O(1), when the first task matches.

Worst case: O(n), when the task is last or does not exist.

### 4.4 Updating and Deleting Tasks

Time Complexity: O(n)

Auxiliary Space Complexity: O(1), excluding variable-length
attribute storage.

The required task must first be located using linear search.

Once the task has been located, updating its fixed-size
attributes requires constant time.

Removing a known LinkedList node can also take constant time,
but locating the task makes the complete deletion operation
O(n).

### 4.5 Retrieving All Tasks

Time Complexity: O(n)

Auxiliary Space Complexity: O(n)

The getAllTasks method creates a separate LinkedList
containing references to the existing tasks.

This prevents callers from directly changing the structure
of the original task collection.

It is a shallow copy rather than a deep copy of every
Task object.

### 4.6 Searching and Filtering

Time Complexity: O(n)

Auxiliary Space Complexity: O(k)

Searching by title or description and filtering by status,
priority, or dates requires traversing the task collection.

Each matching task is added to a result LinkedList.

The resulting list contains k matching tasks.

In the worst case, every task matches, making the
auxiliary space complexity O(n).

Text comparisons may require additional time depending
on the lengths of the strings being compared.

### 4.7 Filtering by Tags

Time Complexity: O(n × t)

Auxiliary Space Complexity: O(k)

The application traverses the tasks and checks their tags.

If each task contains up to t tags, checking all tags
across n tasks may require O(n × t) time.

When the number of tags per task is bounded, this
simplifies to O(n).

### 4.8 Task Status Management

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

Starting, completing, or reopening a task requires
locating the task by ID.

After locating it, updating its status and associated
dates requires constant time.

The linear search dominates the overall complexity.

## 5. TaskSorter Complexity

TaskSorter uses Merge Sort to sort tasks by priority,
due date, or title.

### 5.1 Merge Sort

Merge Sort follows a divide-and-conquer approach.

1. Divide the task collection into smaller collections.
2. Recursively sort each collection.
3. Merge the sorted collections.
4. Return the sorted result.

The recurrence relation is:

T(n) = 2T(n/2) + O(n)

There are approximately log n levels of recursion.

Each level processes n elements.

Therefore:

Time Complexity: O(n log n)

Auxiliary Space Complexity: O(n)

The recursive call stack contributes O(log n) space,
while temporary collections require O(n) space.

### 5.2 Sorting Operations

| Operation | Best Case | Average Case | Worst Case |
|-----------|-----------|--------------|------------|
| Sort by priority | O(n log n) | O(n log n) | O(n log n) |
| Sort by due date | O(n log n) | O(n log n) | O(n log n) |
| Sort by title | O(n log n) | O(n log n) | O(n log n) |

These estimates describe conventional Merge Sort without
an early-exit optimization.

Sorting produces a separate ordered collection without
changing the original task collection's order.

Title comparisons may require additional time depending
on the length of the titles.

### 5.3 Why Merge Sort?

Merge Sort provides predictable worst-case performance.

It is more efficient for large collections than
quadratic sorting algorithms such as Bubble Sort
and Selection Sort.

Its divide-and-conquer approach is also appropriate
for sequential data structures such as LinkedList.

The main trade-off is additional memory usage.

## 6. TaskScheduler Complexity

TaskScheduler uses a PriorityQueue to recommend
unfinished tasks.

Tasks are ordered according to:

1. Higher priority.
2. Earlier due date.
3. Smaller task ID.

Completed tasks are excluded.

### 6.1 PriorityQueue Operations

Java's PriorityQueue is implemented using a heap.

| Operation | Time Complexity |
|-----------|-----------------|
| Add an element | O(log p) |
| Peek at the first element | O(1) |
| Poll the first element | O(log p) |
| Check whether empty | O(1) |

These are the costs of individual queue operations,
not the complete scheduling functions.

### 6.2 Building the PriorityQueue

Time Complexity: O(n + p log p)

Auxiliary Space Complexity: O(p)

TaskScheduler first traverses all n tasks.

Each unfinished task is inserted into the PriorityQueue.

There are p unfinished tasks, and each insertion
requires at most O(log p) time.

Therefore, the overall worst-case time complexity
is O(n log n).

### 6.3 Recommending the Next Task

Time Complexity: O(n log n)

Auxiliary Space Complexity: O(n)

The scheduler constructs a PriorityQueue and retrieves
its first element using poll().

Although retrieving an element from an existing queue
requires O(log p) time, constructing the queue dominates
the complete operation.

### 6.4 Recommended Task Order

Time Complexity: O(n log n)

Auxiliary Space Complexity: O(n)

The scheduler constructs a PriorityQueue and repeatedly
removes the highest-ranked unfinished task.

Each removal requires O(log p) time.

The resulting tasks are stored in a separate LinkedList.

### 6.5 Greedy Available-Time Planner

Time Complexity: O(n log n)

Auxiliary Space Complexity: O(n)

The planner performs the following operations:

1. Build a PriorityQueue of unfinished tasks.
2. Retrieve tasks in recommendation order.
3. Compare each task's duration with the remaining time.
4. Select the task if it fits.
5. Subtract its duration from the remaining time.

Building and processing the PriorityQueue dominates
the overall running time.

The duration comparison and subtraction require
O(1) time per task.

The planner stores selected tasks in a separate LinkedList.

### 6.6 Greedy Algorithm Limitation

The greedy algorithm does not guarantee that the available
time will be used as fully as possible.

Example:

Available time: 120 minutes

| Task | Priority | Duration |
|------|----------|----------|
| Task A | HIGH | 90 minutes |
| Task B | MEDIUM | 60 minutes |
| Task C | MEDIUM | 60 minutes |

The greedy planner selects Task A first.

Remaining time: 30 minutes.

Neither Task B nor Task C fits.

The resulting plan uses 90 minutes.

However, selecting Task B and Task C would use all
120 minutes.

This demonstrates the trade-off between respecting task
priority and maximizing available-time utilization.

## 7. Eisenhower Matrix Complexity

Time Complexity: O(n)

Auxiliary Space Complexity: O(k)

The Eisenhower Matrix categorizes unfinished tasks
using two boolean attributes:

- Important
- Urgent

Each quadrant is generated by traversing the task collection.

| Quadrant | Condition |
|----------|-----------|
| Do First | Important and Urgent |
| Schedule | Important and Not Urgent |
| Delegate | Not Important and Urgent |
| Eliminate | Not Important and Not Urgent |

Generating all four quadrants requires four traversals.

O(4n) simplifies to O(n).

The combined result collections require O(n) space
in the worst case.

## 8. Dashboard Statistics Complexity

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

Dashboard statistics are calculated by traversing
the task collection and counting tasks that satisfy
specific conditions.

These include:

- Completed tasks.
- Pending tasks.
- Overdue tasks.
- Tasks in progress.
- Tasks not started.

Percentage calculations require constant time after
the necessary counts have been obtained.

Even when multiple traversals are performed, the
number of statistics is fixed.

Therefore, the overall time complexity remains O(n).

## 9. FileManager Complexity

### 9.1 Saving Tasks

Time Complexity: O(n)

Auxiliary Space Complexity: O(n)

FileManager retrieves a copy of the task collection
and writes each task to a CSV file.

Each task is converted into a CSV record containing
its attributes and tags.

Assuming bounded record lengths, writing n tasks
requires O(n) time.

The copied LinkedList requires O(n) auxiliary space.

### 9.2 Loading Tasks

Time Complexity: O(n²)

Auxiliary Space Complexity: O(n)

FileManager reads each CSV record, reconstructs a
Task object, and inserts it into TaskManager.

TaskManager checks for duplicate IDs before insertion.

For an initially empty TaskManager, loading n tasks
requires approximately:

0 + 1 + 2 + ... + (n - 1)

This simplifies to:

n(n - 1) / 2

Therefore, the worst-case loading complexity is O(n²).

The loaded tasks require O(n) storage.

This stored task collection is the output of loading.
Excluding the output collection, the loader processes
one CSV record at a time.

### 9.3 CSV Parsing

The CSV parser traverses the characters of each record
and handles commas and quotation marks.

However, the current implementation repeatedly
concatenates immutable Java Strings.

For a record containing L characters, repeated string
copying can result in O(L²) worst-case time.

Using StringBuilder would improve this operation
toward O(L) time.

The task-count complexity estimates above assume
bounded CSV record lengths.

## 10. User Interface Complexity

The CLI and GUI use the same underlying data structures
and algorithms.

The interfaces do not implement separate sorting
or scheduling algorithms.

### CLI

Displaying n tasks requires O(n) time, excluding
variable-length text output costs.

### GUI

Creating graphical task cards for n tasks requires
O(n) time and O(n) graphical components.

Refreshing the Overview page requires recalculating
statistics and generating a task recommendation.

The recommendation operation dominates the worst-case
time complexity, resulting in O(n log n).

### Automatic Saving

The GUI saves tasks after successful modifications.

Since saving traverses the task collection, automatic
saving introduces an additional O(n) time cost
per modification, assuming bounded record lengths.


## 11. Potential Improvements

| Current Approach | Potential Improvement | Benefit |
|------------------|-----------------------|---------|
| LinkedList ID lookup | HashMap<Integer, Task> | Expected O(1) lookup |
| Duplicate-ID traversal | HashMap-based validation | Expected O(1) duplicate check |
| Quadratic file loading | HashMap-based insertion | Expected O(n) loading |
| Rebuilding PriorityQueue | Maintain an updated queue | Faster repeated recommendations |
| Greedy scheduling | Dynamic programming | Improved time utilization |
| String concatenation | StringBuilder | More efficient CSV parsing |
| Full-file automatic saving | Incremental persistence | Reduced repeated file writes |

A dynamic programming-based 0/1 knapsack planner could
maximize time utilization or a defined task-value score.

Its conventional time complexity would be O(n × W),
where W is the available time in minutes.

This is pseudo-polynomial and may require more time
and memory than the current greedy approach.

## 13. Conclusion

DueSoon demonstrates several important data structures
and algorithms studied in CS 2400.

LinkedList provides dynamic task storage.

Linear search supports task retrieval and filtering.

Merge Sort provides efficient and predictable sorting.

PriorityQueue supports task recommendations.

The greedy algorithm provides practical available-time
planning.

CSV persistence preserves task information between sessions.

The primary scalability limitation is quadratic task loading
caused by repeated duplicate-ID validation.

Future improvements can address these limitations while
preserving the application's modular architecture.