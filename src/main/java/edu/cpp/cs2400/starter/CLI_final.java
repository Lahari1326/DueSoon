package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Scanner;

public class CLI_final {

    private TaskManager manager = new TaskManager();
    private Scanner scanner = new Scanner(System.in);
    private FileManager fileManager = new FileManager();
    private String filePath = "tasks.csv";
    private int nextId = 1;
    private TaskSorter sorter = new TaskSorter();
    private TaskScheduler scheduler = new TaskScheduler();


    private void printDueSoon() {
        System.out.println();
        System.out.println("--------------------------------------");
        System.out.println("               DueSoon");
        System.out.println("       Know what to do. When to do.");
        System.out.println("--------------------------------------");

        System.out.println("1. Add your task(s)");
        System.out.println("2. See all your tasks");
        System.out.println("3. Search your task(s)");
        System.out.println("4. Update current task(s)");
        System.out.println("5. Delete task(s)");
        System.out.println("6. Start task(s)");
        System.out.println("7. Check off task(s)");
        System.out.println("8. Reopen task(s)");
        System.out.println("9. Filter task(s)");
        System.out.println("10. View the Eisenhower Matrix");
        System.out.println("11. Dashboard Stats");
        System.out.println("12. Clear all tasks");
        System.out.println("13. Sort Tasks");
        System.out.println("14. Recommended Tasks");
        System.out.println("15. Available-Time Planner");
        System.out.println("0. Save and Exit DueSoon");

        System.out.println("--------------------------------------");
    }


    public void run() {

    // Load previously saved tasks
    int loadedTasks = fileManager.loadTasks(manager, filePath);

    System.out.println("Loaded " + loadedTasks + " saved task(s).");

    boolean running = true;

    while (running == true) {

        printDueSoon();

        int choice = readNumber("Choose an option:");

        if (choice == 0) {

            if (fileManager.saveTasks(manager, filePath)) {
                System.out.println("Tasks saved successfully!");
                running = false;
                System.out.println("Thank you for using DueSoon!");
            }
            else {
                System.out.println("Unable to save tasks. Please try again.");
            }
        }
        else if (choice == 1) {
            addTask();
        }
        else if (choice == 2) {
            displayTasks(manager.getAllTasks());
        }
        else if (choice == 3) {
            searchTasks();
        }
        else if (choice == 4) {
            updateTask();
        }
        else if (choice == 5) {
            deleteTask();
        }
        else if (choice == 6) {
            startTask();
        }
        else if (choice == 7) {
            completeTask();
        }
        else if (choice == 8) {
            reopenTask();
        }
        else if (choice == 9) {
            filterTasks();
        }
        else if (choice == 10) {
            showEisenhowerMatrix();
        }
        else if (choice == 11) {
            showDashboard();
        }
        else if (choice == 12) {
            clearAllTasks();
        }
        else if (choice == 13) {
            sortTasks();
        }
        else if (choice == 14) {
            showRecommendedTasks();
        }
        else if (choice == 15) {
            planAvailableTime();
        }
        else {
            System.out.println("Invalid choice. Try again.");
        }
    }
}
    // ----------------------------------------
    // INPUT VALIDATION
    // ----------------------------------------

    // Read a valid integer

    private int readNumber(String message) {

        System.out.println(message);

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    // Read a non-negative integer

    private int readPositiveNumber(String message) {

        int number = readNumber(message);

        while (number < 0) {
            System.out.println("Number cannot be negative.");
            number = readNumber(message);
        }

        return number;
    }

    // Read a yes or no answer

    private boolean readYesNo(String message) {

        System.out.println(message);

        String answer = scanner.nextLine().toLowerCase();

        while (!answer.equals("yes") && !answer.equals("no")) {

            System.out.println("Please enter yes or no.");

            answer = scanner.nextLine().toLowerCase();
        }

        if (answer.equals("yes")) {
            return true;
        }
        else {
            return false;
        }
    }

    // Read a valid priority

    private Priority readPriority() {

        while (true) {

            System.out.println("Choose priority:");
            System.out.println("1. HIGH");
            System.out.println("2. MEDIUM");
            System.out.println("3. LOW");

            String priority = scanner.nextLine().toLowerCase();

            if (priority.equals("1") || priority.equals("high")) {
                return Priority.HIGH;
            }
            else if (priority.equals("2") || priority.equals("medium")) {
                return Priority.MEDIUM;
            }
            else if (priority.equals("3") || priority.equals("low")) {
                return Priority.LOW;
            }
            else {
                System.out.println("Invalid priority. Try again.");
            }
        }
    }

    // Read a valid status

    private Status readStatus() {

        while (true) {

            System.out.println("Choose status:");
            System.out.println("1. Not Started");
            System.out.println("2. In Progress");
            System.out.println("3. Done");

            String status = scanner.nextLine().toLowerCase();

            if (status.equals("1") || status.equals("not started")) {
                return Status.NOT_STARTED;
            }
            else if (status.equals("2") || status.equals("in progress")) {
                return Status.IN_PROGRESS;
            }
            else if (status.equals("3") || status.equals("done")) {
                return Status.DONE;
            }
            else {
                System.out.println("Invalid status. Try again.");
            }
        }
    }

    // Read a valid date

    private LocalDate readDate(String message, boolean optional) {

        while (true) {

            System.out.println(message);

            String date = scanner.nextLine();

            if (date.isBlank() && optional == true) {
                return null;
            }

            try {
                return LocalDate.parse(date);
            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date.");
                System.out.println("Use YYYY-MM-DD format.");
                System.out.println("Example: 2026-12-09");
            }
        }
    }

    // ----------------------------------------
    // TASK CREATION
    // ----------------------------------------

    // Collect task information

    private Task readTask(int id, Status status,
                          LocalDate startDate, LocalDate endDate) {

        System.out.println("Enter task title:");

        String title = scanner.nextLine();

        while (title.isBlank()) {

            System.out.println("Title cannot be empty.");
            System.out.println("Enter task title:");

            title = scanner.nextLine();
        }

        System.out.println("Enter task description:");

        String description = scanner.nextLine();

        Priority priority = readPriority();

        LocalDate dueDate = readDate(
            "Enter due date (YYYY-MM-DD or leave blank):",
            true
        );

        int estimatedDuration = readPositiveNumber(
            "Estimated duration in minutes:"
        );

        boolean important = readYesNo(
            "Is the task important? (yes/no)"
        );

        boolean urgency = readYesNo(
            "Is the task urgent? (yes/no)"
        );

        Task task = new Task(
            id,
            title,
            description,
            status,
            priority,
            startDate,
            endDate,
            dueDate,
            estimatedDuration,
            important,
            urgency
        );

        int numberOfTags = readPositiveNumber(
            "How many tags do you want to add?"
        );

        for (int i = 0; i < numberOfTags; i++) {

            System.out.println("Enter tag " + (i + 1) + ":");

            String tag = scanner.nextLine();

            while (tag.isBlank()) {
                System.out.println("Tag cannot be empty.");
                tag = scanner.nextLine();
            }

            task.addTag(tag);
        }

        return task;
    }

    // Add one or multiple tasks

    public void addTask() {

        boolean adding = true;

        while (adding == true) {

            while (manager.searchTask(nextId) != null) {
                nextId++;
            }

            Task task = readTask(
                nextId,
                Status.NOT_STARTED,
                null,
                null
            );

            if (manager.addTask(task)) {

                System.out.println("Task added successfully!");
                System.out.println("Your task ID is: " + nextId);

                nextId++;
            }
            else {
                System.out.println("Unable to add task.");
            }

            adding = readYesNo(
                "Want to add another task? (yes/no)"
            );
        }
    }

    // ----------------------------------------
    // DISPLAY TASKS
    // ----------------------------------------

    // Display a single task

    public void displayTask(Task task) {

        System.out.println("--------------------------------------");

        System.out.println("ID: " + task.getId());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Description: " + task.getDescription());
        System.out.println("Status: " + task.getStatus());
        System.out.println("Priority: " + task.getPriority());

        if (task.getStartDate() == null) {
            System.out.println("Start Date: Not started");
        }
        else {
            System.out.println("Start Date: " + task.getStartDate());
        }

        if (task.getEndDate() == null) {
            System.out.println("End Date: Not completed");
        }
        else {
            System.out.println("End Date: " + task.getEndDate());
        }

        if (task.getDueDate() == null) {
            System.out.println("Due Date: No deadline");
        }
        else {
            System.out.println("Due Date: " + task.getDueDate());
        }

        System.out.println(
            "Duration: " + task.getEstimatedDuration() + " minutes"
        );

        System.out.println("Important: " + task.isImportant());
        System.out.println("Urgent: " + task.isUrgent());
        System.out.println("Tags: " + task.getTags());

        if (task.getStatus() != Status.DONE &&
            task.getDueDate() != null &&
            task.getDueDate().isBefore(LocalDate.now())) {

            System.out.println("WARNING: OVERDUE!");
        }

        System.out.println("--------------------------------------");
    }

    // Display multiple tasks

    public void displayTasks(LinkedList<Task> tasks) {

        if (tasks.size() == 0) {
            System.out.println("No tasks found.");
        }

        for (Task existingTask : tasks) {
            displayTask(existingTask);
        }
    }

    // Display IDs and titles for quick selection

    private void displayTaskIds() {

        LinkedList<Task> tasks = manager.getAllTasks();

        System.out.println("--------------------------------------");

        for (Task existingTask : tasks) {

            System.out.println(
                existingTask.getId() + ". " +
                existingTask.getTitle() + " | " +
                existingTask.getStatus()
            );
        }

        System.out.println("--------------------------------------");
    }

    // ----------------------------------------
    // SEARCHING
    // ----------------------------------------

    public void searchTasks() {

        boolean searching = true;

        while (searching == true) {

            System.out.println("1. Search by ID");
            System.out.println("2. Search by Title");
            System.out.println("3. Search by Description");
            System.out.println("0. Return to main menu");

            int choice = readNumber("Choose an option:");

            if (choice == 0) {
                searching = false;
            }
            else if (choice == 1) {

                int id = readNumber("Enter task ID:");

                Task task = manager.searchTask(id);

                if (task == null) {
                    System.out.println("Task not found.");
                }
                else {
                    displayTask(task);
                }
            }
            else if (choice == 2) {

                System.out.println("Enter keyword:");

                String keyword = scanner.nextLine();

                displayTasks(manager.searchByTitle(keyword));
            }
            else if (choice == 3) {

                System.out.println("Enter keyword:");

                String keyword = scanner.nextLine();

                displayTasks(manager.searchByDescription(keyword));
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // ----------------------------------------
    // UPDATE TASKS
    // ----------------------------------------

    public void updateTask() {

        boolean updating = true;

        while (updating == true) {

            if (manager.getTotalTaskCount() == 0) {
                System.out.println("There are no tasks to update.");
                return;
            }

            displayTaskIds();

            int id = readNumber(
                "Enter task ID to update (0 to go back):"
            );

            if (id == 0) {
                updating = false;
            }
            else {

                Task existingTask = manager.searchTask(id);

                if (existingTask == null) {
                    System.out.println("Task not found.");
                }
                else {

                    displayTask(existingTask);

                    System.out.println("Enter the updated information:");

                    Task task = readTask(
                        id,
                        existingTask.getStatus(),
                        existingTask.getStartDate(),
                        existingTask.getEndDate()
                    );

                    if (manager.updateTask(task)) {

                        // Remove old tags

                        for (String tag : existingTask.getTags()) {
                            existingTask.removeTag(tag);
                        }

                        // Add updated tags

                        for (String tag : task.getTags()) {
                            existingTask.addTag(tag);
                        }

                        System.out.println("Task updated successfully!");
                    }
                    else {
                        System.out.println("Unable to update task.");
                    }
                }
            }
        }
    }

    // ----------------------------------------
    // DELETE TASKS
    // ----------------------------------------

    public void deleteTask() {

        boolean deleting = true;

        while (deleting == true) {

            if (manager.getTotalTaskCount() == 0) {
                System.out.println("There are no tasks to delete.");
                return;
            }

            displayTaskIds();

            int id = readNumber(
                "Enter task ID to delete (0 to go back):"
            );

            if (id == 0) {
                deleting = false;
            }
            else {

                Task task = manager.searchTask(id);

                if (task == null) {
                    System.out.println("Task not found.");
                }
                else {

                    boolean confirmed = readYesNo(
                        "Delete " + task.getTitle() + "? (yes/no)"
                    );

                    if (confirmed == true) {

                        if (manager.deleteTask(id)) {
                            System.out.println("Task deleted successfully!");
                        }
                        else {
                            System.out.println("Unable to delete task.");
                        }
                    }
                    else {
                        System.out.println("Deletion cancelled.");
                    }
                }
            }
        }
    }

    // ----------------------------------------
    // START TASKS
    // ----------------------------------------

    public void startTask() {

        boolean starting = true;

        while (starting == true) {

            if (manager.getTotalTaskCount() == 0) {
                System.out.println("There are no tasks to start.");
                return;
            }

            displayTaskIds();

            int id = readNumber(
                "Enter task ID to start (0 to go back):"
            );

            if (id == 0) {
                starting = false;
            }
            else {

                Task task = manager.searchTask(id);

                if (task == null) {
                    System.out.println("Task not found.");
                }
                else if (task.getStatus() == Status.DONE) {
                    System.out.println("Reopen this task before starting it.");
                }
                else if (task.getStatus() == Status.IN_PROGRESS) {
                    System.out.println("This task is already in progress.");
                }
                else if (manager.startTask(id)) {
                    System.out.println("Task is now in progress!");
                }
            }
        }
    }

    // ----------------------------------------
    // COMPLETE TASKS
    // ----------------------------------------

    public void completeTask() {

        boolean completing = true;

        while (completing == true) {

            if (manager.getTotalTaskCount() == 0) {
                System.out.println("There are no tasks to complete.");
                return;
            }

            displayTaskIds();

            int id = readNumber(
                "Enter task ID to check off (0 to go back):"
            );

            if (id == 0) {
                completing = false;
            }
            else {

                Task task = manager.searchTask(id);

                if (task == null) {
                    System.out.println("Task not found.");
                }
                else if (task.getStatus() == Status.DONE) {
                    System.out.println("This task is already completed.");
                }
                else if (manager.completeTask(id)) {
                    System.out.println("Task completed!");
                }
            }
        }
    }

    // ----------------------------------------
    // REOPEN TASKS
    // ----------------------------------------

    public void reopenTask() {

        boolean reopening = true;

        while (reopening == true) {

            if (manager.getTotalTaskCount() == 0) {
                System.out.println("There are no tasks to reopen.");
                return;
            }

            displayTaskIds();

            int id = readNumber(
                "Enter task ID to reopen (0 to go back):"
            );

            if (id == 0) {
                reopening = false;
            }
            else {

                Task task = manager.searchTask(id);

                if (task == null) {
                    System.out.println("Task not found.");
                }
                else if (task.getStatus() != Status.DONE) {
                    System.out.println("This task is not completed.");
                }
                else if (manager.reopenTask(id)) {
                    System.out.println("Task reopened!");
                }
            }
        }
    }

    // ----------------------------------------
    // FILTERING
    // ----------------------------------------

    public void filterTasks() {

        boolean filtering = true;

        while (filtering == true) {

            System.out.println("1. Filter by Status");
            System.out.println("2. Filter by Priority");
            System.out.println("3. Filter by Date Range");
            System.out.println("4. Filter by Tags");
            System.out.println("5. View Overdue Tasks");
            System.out.println("0. Return to main menu");

            int choice = readNumber("Choose an option:");

            if (choice == 0) {
                filtering = false;
            }
            else if (choice == 1) {

                Status status = readStatus();

                displayTasks(manager.filterByStatus(status));
            }
            else if (choice == 2) {

                Priority priority = readPriority();

                displayTasks(manager.filterByPriority(priority));
            }
            else if (choice == 3) {

                filterDates();
            }
            else if (choice == 4) {

                System.out.println("Enter tag:");

                String tag = scanner.nextLine();

                displayTasks(manager.filterByTag(tag));
            }
            else if (choice == 5) {

                displayTasks(manager.getOverdueTasks());
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Filter by date range

    private void filterDates() {

        System.out.println("1. Start Date");
        System.out.println("2. End Date");
        System.out.println("3. Due Date");
        System.out.println("0. Go back");

        int choice = readNumber("Choose a date type:");

        DateType dateType;

        if (choice == 0) {
            return;
        }
        else if (choice == 1) {
            dateType = DateType.START_DATE;
        }
        else if (choice == 2) {
            dateType = DateType.END_DATE;
        }
        else if (choice == 3) {
            dateType = DateType.DUE_DATE;
        }
        else {
            System.out.println("Invalid date type.");
            return;
        }

        LocalDate fromDate = readDate(
            "Enter beginning date (YYYY-MM-DD):",
            false
        );

        LocalDate toDate = readDate(
            "Enter ending date (YYYY-MM-DD):",
            false
        );

        while (fromDate.isAfter(toDate)) {

            System.out.println(
                "Ending date cannot be before beginning date."
            );

            toDate = readDate(
                "Enter ending date again:",
                false
            );
        }

        displayTasks(
            manager.filterByDateRange(dateType, fromDate, toDate)
        );
    }

    // ----------------------------------------
    // EISENHOWER MATRIX
    // ----------------------------------------

    public void showEisenhowerMatrix() {

        System.out.println();
        System.out.println("========== EISENHOWER MATRIX ==========");

        System.out.println();
        System.out.println("DO FIRST: Important and Urgent");

        displayTasks(manager.getImpUrgTasks());

        System.out.println();
        System.out.println("SCHEDULE: Important but Not Urgent");

        displayTasks(manager.getImpNotUrgTasks());

        System.out.println();
        System.out.println("DELEGATE: Not Important but Urgent");

        displayTasks(manager.getNotImpUrgTasks());

        System.out.println();
        System.out.println("ELIMINATE: Not Important and Not Urgent");

        displayTasks(manager.getNotImpNotUrgTasks());
    }

    // ----------------------------------------
    // DASHBOARD STATISTICS
    // ----------------------------------------

    public void showDashboard() {

        System.out.println();
        System.out.println("========== DASHBOARD STATS ==========");

        System.out.println(
            "Total Tasks: " + manager.getTotalTaskCount()
        );

        System.out.println(
            "Completed Tasks: " + manager.getCompletedTaskCount()
        );

        System.out.println(
            "Pending Tasks: " + manager.getPendingTaskCount()
        );

        System.out.println(
            "Overdue Tasks: " + manager.getOverdueTaskCount()
        );

        System.out.println(
            "Completed: " + manager.getCompletionPercentage() + "%"
        );

        System.out.println(
            "In Progress: " + manager.getInProgressPercentage() + "%"
        );

        System.out.println(
            "Not Started: " + manager.getNotStartedPercentage() + "%"
        );

        System.out.println("--------------------------------------");
    }

    // ----------------------------------------
    // CLEAR ALL TASKS
    // ----------------------------------------

    public void clearAllTasks() {

        if (manager.getTotalTaskCount() == 0) {
            System.out.println("There are no tasks to clear.");
            return;
        }

        boolean confirmed = readYesNo(
            "Are you sure you want to delete ALL tasks? (yes/no)"
        );

        if (confirmed == true) {

            manager.clearAllTasks();

            System.out.println("All tasks cleared.");
        }
        else {
            System.out.println("Operation cancelled.");
        }
    }

    // Sort tasks without changing the original list
    private void sortTasks() {
        while (true) {
            System.out.println("1. Sort by Priority");
            System.out.println("2. Sort by Due Date");
            System.out.println("3. Sort by Title");
            System.out.println("0. Return to main menu");

            int choice = readNumber("Choose an option:");
            if (choice == 0) {
                return;
            }
            else if (choice == 1) {
                displayTasks(sorter.sortByPriority(manager.getAllTasks()));
            }
            else if (choice == 2) {
                displayTasks(sorter.sortByDueDate(manager.getAllTasks()));
            }
            else if (choice == 3) {
                displayTasks(sorter.sortByTitle(manager.getAllTasks()));
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Display recommendations from the priority queue
    private void showRecommendedTasks() {
        Task next = scheduler.recommendNextTask(manager.getAllTasks());
        if (next == null) {
            System.out.println("No pending tasks.");
            return;
        }

        System.out.println("========== RECOMMENDED NEXT TASK ==========");
        displayTask(next);

        System.out.println("========== RECOMMENDED TASK ORDER ==========");
        displayTasks(scheduler.getRecommendedOrder(manager.getAllTasks()));
    }

    // Plan tasks within the available time
    private void planAvailableTime() {
        int minutes = readPositiveNumber("Available minutes (0 to go back):");
        if (minutes == 0) {
            return;
        }

        LinkedList<Task> plan =
            scheduler.planForAvailableTime(manager.getAllTasks(), minutes);

        System.out.println("========== AVAILABLE-TIME PLAN ==========");
        displayTasks(plan);

        int total = 0;
        for (Task task : plan) {
            total += task.getEstimatedDuration();
        }

        System.out.println("Planned time: " + total + " minutes");
        System.out.println("Remaining time: " + (minutes - total) + " minutes");
    }
}
