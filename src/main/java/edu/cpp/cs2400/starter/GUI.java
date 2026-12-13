package edu.cpp.cs2400.starter;

import javax.swing.JPanel;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.Box;
import java.util.LinkedList;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GUI {

    private TaskManager manager = new TaskManager();
    private JFrame frame = new JFrame();
    private JPanel sideBarPanel = new JPanel();
    private JPanel mainPanel = new JPanel();
    private TaskScheduler scheduler = new TaskScheduler();
    private int nextId = 1;
    private FileManager fileManager = new FileManager();
    private TaskSorter sorter = new TaskSorter();
    private String filePath = "tasks.csv";

    // DueSoon colors
    private Color background = new Color(10, 10, 10);
    private Color magenta = new Color(255, 0, 128);
    private Color green = new Color(0, 255, 204);
    private Color yellow = new Color(255, 255, 0);
    private Color blue = new Color(0, 0, 255);
    private Color red = new Color(255, 0, 0);
    private Color text = new Color(238, 238, 238);
    private Color sidebar = new Color(16, 16, 16);
    private Color card = new Color(21, 21, 21);

    // Display the application window
    public void showWindow() {
        fileManager.loadTasks(manager, filePath);
        frame.setTitle("DueSoon");
        frame.setSize(1200, 800);
        frame.getContentPane().setBackground(background);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (fileManager.saveTasks(manager, filePath)) frame.dispose();
                else JOptionPane.showMessageDialog(frame, "Unable to save tasks. Please try again.");
            }
        });
        frame.setLocationRelativeTo(null);

        createSidebar();
        createMainPanel();
        showOverview();

        frame.setVisible(true);
    }

    // Sidebar
    private void createSidebar() {

        sideBarPanel.setBackground(sidebar);
        sideBarPanel.setPreferredSize(new Dimension(250, 800));
        sideBarPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        sideBarPanel.setLayout(new BoxLayout(sideBarPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("DueSoon");
        title.setForeground(magenta);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel tagline = new JLabel("Know what to do. When to do.");
        tagline.setForeground(text);
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        JButton overview = new JButton("Overview");
        overview.setBackground(sidebar);
        overview.setForeground(text);
        overview.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        overview.addActionListener(e -> showOverview());

        JButton myTasks = new JButton("My Tasks");
        myTasks.setBackground(sidebar);
        myTasks.setForeground(text);
        myTasks.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        myTasks.addActionListener(e -> showMyTasks());

        JButton planning = new JButton("Planning Intelligence");
        planning.setBackground(sidebar);
        planning.setForeground(text);
        planning.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        planning.addActionListener(e -> showPlanning());

        sideBarPanel.add(title);
        sideBarPanel.add(tagline);
        sideBarPanel.add(Box.createVerticalStrut(30));
        sideBarPanel.add(overview);
        sideBarPanel.add(myTasks);
        sideBarPanel.add(planning);
        for (JButton button : new JButton[]{overview, myTasks, planning}) {
            button.setAlignmentX(0f);
            button.setMaximumSize(new Dimension(220, 42));
            button.setHorizontalAlignment(JButton.LEFT);
        }
        title.setAlignmentX(0f);
        tagline.setAlignmentX(0f);

        frame.add(sideBarPanel, BorderLayout.WEST);
    }

    // Main workspace
    private void createMainPanel() {

    mainPanel.setBackground(background);
    mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    JScrollPane scrollPane = new JScrollPane(mainPanel);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16);
    scrollPane.setBorder(null);

    frame.add(scrollPane, BorderLayout.CENTER);
}

    // Overview page
    private void showOverview() {

        mainPanel.removeAll();

        JLabel heading = new JLabel("Overview");
        heading.setForeground(magenta);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));

        mainPanel.add(heading);

        // Statistics panel
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(background);
        statsPanel.setLayout(new GridLayout(1, 4, 15, 15));
        statsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        // Total Tasks
        JLabel totalTasks = new JLabel(
            "Total Tasks: " + manager.getTotalTaskCount()
        );
        totalTasks.setForeground(magenta);
        totalTasks.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel totalCard = new JPanel();
        totalCard.setBackground(card);
        totalCard.add(totalTasks);

        // Pending Tasks
        JLabel pendingTasks = new JLabel(
            "Pending Tasks: " + manager.getPendingTaskCount()
        );
        pendingTasks.setForeground(text);
        pendingTasks.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel pendingCard = new JPanel();
        pendingCard.setBackground(card);
        pendingCard.add(pendingTasks);

        // Completed Tasks
        JLabel completedTasks = new JLabel(
            "Completed: " + manager.getCompletedTaskCount()
        );
        completedTasks.setForeground(green);
        completedTasks.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel completedCard = new JPanel();
        completedCard.setBackground(card);
        completedCard.add(completedTasks);

        // Overdue Tasks
        JLabel overdueTasks = new JLabel(
            "Overdue Tasks: " + manager.getOverdueTaskCount()
        );
        overdueTasks.setForeground(red);
        overdueTasks.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JPanel overdueCard = new JPanel();
        overdueCard.setBackground(card);
        overdueCard.add(overdueTasks);

        statsPanel.add(totalCard);
        statsPanel.add(pendingCard);
        statsPanel.add(completedCard);
        statsPanel.add(overdueCard);

        mainPanel.add(statsPanel);

        // Task Progress
        JLabel progressHeading = new JLabel("Task Progress");
        progressHeading.setForeground(text);
        progressHeading.setFont(new Font("Segoe UI", Font.BOLD, 22));

        // Completed
        JLabel completedLabel = new JLabel("Completed");
        completedLabel.setForeground(text);

        JProgressBar completedBar = new JProgressBar(0, 100);
        completedBar.setValue((int) manager.getCompletionPercentage());
        completedBar.setForeground(green);
        completedBar.setBackground(card);
        completedBar.setStringPainted(true);

        // In Progress
        JLabel inProgressLabel = new JLabel("In Progress");
        inProgressLabel.setForeground(text);

        JProgressBar InProgressBar = new JProgressBar(0, 100);
        InProgressBar.setValue((int) manager.getInProgressPercentage());
        InProgressBar.setForeground(yellow);
        InProgressBar.setBackground(card);
        InProgressBar.setStringPainted(true);

        // Not Started
        JLabel notStartedLabel = new JLabel("Not Started");
        notStartedLabel.setForeground(text);

        JProgressBar NotStartedBar = new JProgressBar(0, 100);
        NotStartedBar.setValue((int) manager.getNotStartedPercentage());
        NotStartedBar.setForeground(blue);
        NotStartedBar.setBackground(card);
        NotStartedBar.setStringPainted(true);

        mainPanel.add(progressHeading);

        mainPanel.add(completedLabel);
        mainPanel.add(completedBar);

        mainPanel.add(inProgressLabel);
        mainPanel.add(InProgressBar);

        mainPanel.add(notStartedLabel);
        mainPanel.add(NotStartedBar);

        // Recommended Next Task
        JLabel recommendedHeading = new JLabel("Recommended Next Task");
        recommendedHeading.setForeground(magenta);
        recommendedHeading.setFont(new Font("Segoe UI", Font.BOLD, 22));

        mainPanel.add(recommendedHeading);

        JPanel recommendedCard = new JPanel();
        recommendedCard.setBackground(card);
        recommendedCard.setLayout(
            new BoxLayout(recommendedCard, BoxLayout.Y_AXIS)
        );
        recommendedCard.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 150)
        );

        Task recommendedTask =
            scheduler.recommendNextTask(manager.getAllTasks());

        if (recommendedTask == null) {

            JLabel noTasks = new JLabel("No pending tasks!");
            noTasks.setForeground(text);
            recommendedCard.add(noTasks);

        }
        else {

            JLabel taskTitle = new JLabel(recommendedTask.getTitle());
            taskTitle.setForeground(magenta);
            taskTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));

            JLabel taskPriority = new JLabel(
                "Priority: " + recommendedTask.getPriority()
            );
            taskPriority.setForeground(text);

            JLabel taskDuration = new JLabel(
                "Duration: " + recommendedTask.getEstimatedDuration()
                + " minutes"
            );
            taskDuration.setForeground(text);

            JLabel taskDeadline = new JLabel(
                "Due Date: " + recommendedTask.getDueDate()
            );
            taskDeadline.setForeground(text);

            if (recommendedTask.getDueDate() == null) {
                taskDeadline.setText("Due Date: No deadline");
            }

            recommendedCard.add(taskTitle);
            recommendedCard.add(taskPriority);
            recommendedCard.add(taskDuration);
            recommendedCard.add(taskDeadline);
        }

        mainPanel.add(recommendedCard);

        refreshPanel();
    }

    // My Tasks page
    private void showMyTasks() {
        displayMyTasks(manager.getAllTasks());
    }

    private void displayMyTasks(LinkedList<Task> tasks) {

    mainPanel.removeAll();

    JLabel heading = new JLabel("My Tasks");
    heading.setForeground(magenta);
    heading.setFont(new Font("Segoe UI", Font.BOLD, 28));

    JButton addTask = new JButton("+ Add Task");
    addTask.setBackground(magenta);
    addTask.setForeground(text);
    addTask.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    addTask.addActionListener(e -> showAddTaskForm());

    mainPanel.add(heading);
    mainPanel.add(addTask);

    JPanel controls = new JPanel();
    controls.setBackground(card);
    JTextField search = new JTextField(14);
    JButton find = new JButton("Search title");
    find.addActionListener(e -> displayMyTasks(manager.searchByTitle(search.getText())));
    controls.add(search);
    controls.add(find);
    JButton reset = new JButton("Show all");
    reset.addActionListener(e -> showMyTasks());
    controls.add(reset);
    mainPanel.add(controls);

    JPanel sorting = new JPanel();
    sorting.setBackground(card);
    JButton byPriority = new JButton("Sort priority");
    byPriority.addActionListener(e -> displayMyTasks(sorter.sortByPriority(manager.getAllTasks())));
    JButton byDate = new JButton("Sort deadline");
    byDate.addActionListener(e -> displayMyTasks(sorter.sortByDueDate(manager.getAllTasks())));
    JButton byTitle = new JButton("Sort title");
    byTitle.addActionListener(e -> displayMyTasks(sorter.sortByTitle(manager.getAllTasks())));
    sorting.add(byPriority); sorting.add(byDate); sorting.add(byTitle);
    mainPanel.add(sorting);

    JPanel filters = new JPanel();
    filters.setBackground(card);
    JComboBox<Status> statuses = new JComboBox<>(Status.values());
    JComboBox<Priority> priorities = new JComboBox<>(Priority.values());
    JButton statusButton = new JButton("Filter status");
    statusButton.addActionListener(e -> displayMyTasks(manager.filterByStatus((Status) statuses.getSelectedItem())));
    JButton priorityButton = new JButton("Filter priority");
    priorityButton.addActionListener(e -> displayMyTasks(manager.filterByPriority((Priority) priorities.getSelectedItem())));
    JButton overdue = new JButton("Overdue");
    overdue.addActionListener(e -> displayMyTasks(manager.getOverdueTasks()));
    filters.add(statuses); filters.add(statusButton); filters.add(priorities); filters.add(priorityButton); filters.add(overdue);
    mainPanel.add(filters);
    for (JPanel panel : new JPanel[]{controls, sorting, filters}) {
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
    }
    if (tasks.isEmpty()) {
        JLabel empty = new JLabel("No matching tasks.");
        empty.setForeground(text);
        mainPanel.add(empty);
    }

    for (Task task : tasks) {

        JPanel taskCard = new JPanel();
        taskCard.setBackground(card);
        taskCard.setLayout(new BoxLayout(taskCard, BoxLayout.Y_AXIS));
        taskCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        JLabel title = new JLabel(task.getId() + ". " + task.getTitle());
        title.setForeground(magenta);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel description = new JLabel(task.getDescription());
        description.setForeground(text);

        JLabel status = new JLabel("Status: " + task.getStatus());
        status.setForeground(text);

        JLabel priority = new JLabel("Priority: " + task.getPriority());
        priority.setForeground(text);

        JLabel deadline = new JLabel("Due Date: " + task.getDueDate());
        deadline.setForeground(text);

        if (task.getDueDate() == null) {
            deadline.setText("Due Date: No deadline");
        }

        JLabel duration = new JLabel(
            "Duration: " + task.getEstimatedDuration() + " minutes"
        );
        duration.setForeground(text);

        JLabel tags = new JLabel("Tags: " + task.getTags());
        tags.setForeground(text);

        // Highlight overdue tasks
        if (task.getStatus() != Status.DONE &&
            task.getDueDate() != null &&
            task.getDueDate().isBefore(LocalDate.now())) {

            deadline.setForeground(red);
            deadline.setText("OVERDUE: " + task.getDueDate());
        }

        // Start Task
        JButton startButton = new JButton("Start");
        startButton.setBackground(sidebar);
        startButton.setForeground(text);

        startButton.setEnabled(
            task.getStatus() == Status.NOT_STARTED
        );

        startButton.addActionListener(e -> {
            if (manager.startTask(task.getId())) saveData();
            showMyTasks();
        });

        // Complete Task
        JButton completeButton = new JButton("Complete");
        completeButton.setBackground(green);
        completeButton.setForeground(Color.BLACK);

        completeButton.setEnabled(
            task.getStatus() != Status.DONE
        );

        completeButton.addActionListener(e -> {
            if (manager.completeTask(task.getId())) saveData();
            showMyTasks();
        });

        // Reopen Task
        JButton reopenButton = new JButton("Reopen");
        reopenButton.setBackground(sidebar);
        reopenButton.setForeground(text);

        reopenButton.setEnabled(
            task.getStatus() == Status.DONE
        );

        reopenButton.addActionListener(e -> {
            if (manager.reopenTask(task.getId())) saveData();
            showMyTasks();
        });

        // Delete Task
        JButton deleteButton = new JButton("Delete");
        deleteButton.setBackground(red);
        deleteButton.setForeground(text);

        deleteButton.addActionListener(e -> {

            int result = JOptionPane.showConfirmDialog(
                frame,
                "Delete " + task.getTitle() + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                if (manager.deleteTask(task.getId())) saveData();
                showMyTasks();
            }
        });

        // Keep all buttons in one row
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(card);

        buttonPanel.add(startButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(reopenButton);
        JButton editButton = new JButton("Edit");
        editButton.addActionListener(e -> showTaskForm(task));
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        // Display task information
        taskCard.add(title);
        taskCard.add(description);
        taskCard.add(status);
        taskCard.add(priority);
        taskCard.add(deadline);
        taskCard.add(duration);
        taskCard.add(tags);
        taskCard.add(buttonPanel);

        taskCard.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        mainPanel.add(taskCard);
        mainPanel.add(Box.createVerticalStrut(10));
    }

    refreshPanel();
}
    // Add Task form 
    private void showAddTaskForm() {
        showTaskForm(null);
    }

    private void showTaskForm(Task existing) {
    // Input fields
    JTextField titleField = new JTextField(20);
    JTextField descriptionField = new JTextField(20);
    JTextField dueDateField = new JTextField(20);
    JTextField durationField = new JTextField(20);
    JTextField tagsField = new JTextField(20);
    // Priority dropdown
    JComboBox<Priority> priorityField = new JComboBox<>(Priority.values());
    // Importance and urgency
    JCheckBox importantField = new JCheckBox("Important");
    JCheckBox urgentField = new JCheckBox("Urgent");

    if (existing != null) {
        titleField.setText(existing.getTitle());
        descriptionField.setText(existing.getDescription());
        dueDateField.setText(existing.getDueDate() == null ? "" : existing.getDueDate().toString());
        durationField.setText(String.valueOf(existing.getEstimatedDuration()));
        tagsField.setText(String.join(",", existing.getTags()));
        priorityField.setSelectedItem(existing.getPriority());
        importantField.setSelected(existing.isImportant());
        urgentField.setSelected(existing.isUrgent());
    }
    // Create the form for display purposes
    JPanel formPanel = new JPanel();
    formPanel.setLayout(new GridLayout(8, 2, 10, 10));

    formPanel.add(new JLabel("Title:"));
    formPanel.add(titleField);

    formPanel.add(new JLabel("Description:"));
    formPanel.add(descriptionField);

    formPanel.add(new JLabel("Priority:"));
    formPanel.add(priorityField);

    formPanel.add(new JLabel("Due Date (YYYY-MM-DD):"));
    formPanel.add(dueDateField);

    formPanel.add(new JLabel("Duration (minutes):"));
    formPanel.add(durationField);

    formPanel.add(new JLabel("Tags (comma separated):"));
    formPanel.add(tagsField);

    formPanel.add(new JLabel("Importance:"));
    formPanel.add(importantField);

    formPanel.add(new JLabel("Urgency:"));
    formPanel.add(urgentField);

    int result = JOptionPane.showConfirmDialog(
        frame,
        formPanel,
        existing == null ? "Add New Task" : "Edit Task",
        JOptionPane.OK_CANCEL_OPTION
    );

    if (result == JOptionPane.OK_OPTION) {

    String title = titleField.getText();
    String description = descriptionField.getText();
    Priority priority = (Priority) priorityField.getSelectedItem();

    boolean important = importantField.isSelected();
    boolean urgency = urgentField.isSelected();

    String tags = tagsField.getText();

    if (title.isBlank()) {
    JOptionPane.showMessageDialog(frame, "Title cannot be empty!");
    return;
}

try {

    LocalDate dueDate = null;

    if (!dueDateField.getText().isBlank()) {
        dueDate = LocalDate.parse(dueDateField.getText());
    }

    int duration = Integer.parseInt(durationField.getText());

    if (duration < 0) {
        JOptionPane.showMessageDialog(frame, "Duration cannot be negative!");
        return;
    }

    while (manager.searchTask(nextId) != null) {
        nextId++;
    }

    Task task = new Task(
        existing == null ? nextId : existing.getId(),
        title,
        description,
        existing == null ? Status.NOT_STARTED : existing.getStatus(),
        priority,
        existing == null ? null : existing.getStartDate(),
        existing == null ? null : existing.getEndDate(),
        dueDate,
        duration,
        important,
        urgency
    );

    // Add tags
    if (!tags.isBlank()) {
        for (String tag : tags.split(",")) {
            if (!tag.isBlank()) {
                task.addTag(tag.strip());
            }
        }
    }

    // Save task
    if (existing == null ? manager.addTask(task) : manager.updateTask(task)) {
        if (existing == null) nextId++;
        else {
            Task updated = manager.searchTask(existing.getId());
            for (String tag : updated.getTags()) updated.removeTag(tag);
            for (String tag : task.getTags()) updated.addTag(tag);
        }
        if (saveData()) JOptionPane.showMessageDialog(frame, "Task saved successfully!");
        showMyTasks();
    }
    else {
        JOptionPane.showMessageDialog(frame, "Unable to add task.");
    }

}
catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(frame, "Enter a valid duration.");
}
catch (java.time.format.DateTimeParseException e) {
    JOptionPane.showMessageDialog(frame, "Enter a valid date (YYYY-MM-DD).");
}
}

}

    private void refreshPanel() {
        for (java.awt.Component c : mainPanel.getComponents()) {
            if (c instanceof javax.swing.JComponent item) item.setAlignmentX(0f);
        }
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private JLabel label(String value, Color color, int size) {
        JLabel label = new JLabel(value);
        label.setForeground(color);
        label.setFont(new Font("Segoe UI", Font.PLAIN, size));
        return label;
    }

    private void showPlanning() {
        mainPanel.removeAll();
        mainPanel.add(label("Planning Intelligence", magenta, 28));
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(label("Available-Time Planner", text, 22));
        JPanel controls = new JPanel();
        controls.setBackground(card);
        JTextField minutes = new JTextField(10);
        JButton plan = new JButton("Find Tasks");
        controls.add(label("Available minutes:", text, 15));
        controls.add(minutes);
        controls.add(plan);
        controls.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        mainPanel.add(controls);
        JPanel results = new JPanel();
        results.setBackground(card);
        results.setLayout(new BoxLayout(results, BoxLayout.Y_AXIS));
        mainPanel.add(results);
        plan.addActionListener(e -> {
            try {
                int available = Integer.parseInt(minutes.getText().strip());
                if (available <= 0) throw new NumberFormatException();
                LinkedList<Task> selected = scheduler.planForAvailableTime(manager.getAllTasks(), available);
                results.removeAll();
                int total = 0;
                if (selected.isEmpty()) results.add(label("No tasks fit.", text, 15));
                for (Task task : selected) {
                    results.add(label(task.getTitle() + " | " + task.getEstimatedDuration() + " min", text, 15));
                    total += task.getEstimatedDuration();
                }
                results.add(label("Planned: " + total + " min | Remaining: " + (available - total) + " min", green, 16));
                refreshPanel();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a positive whole number of minutes.");
            }
        });
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(label("Eisenhower Matrix", magenta, 22));
        JPanel matrix = new JPanel(new GridLayout(2, 2, 10, 10));
        matrix.setBackground(background);
        matrix.add(quadrant("DO FIRST", red, manager.getImpUrgTasks()));
        matrix.add(quadrant("SCHEDULE", green, manager.getImpNotUrgTasks()));
        matrix.add(quadrant("DELEGATE", yellow, manager.getNotImpUrgTasks()));
        matrix.add(quadrant("ELIMINATE", text, manager.getNotImpNotUrgTasks()));
        mainPanel.add(matrix);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(label("Recommended Task Order", magenta, 22));
        int position = 1;
        LinkedList<Task> order = scheduler.getRecommendedOrder(manager.getAllTasks());
        if (order.isEmpty()) mainPanel.add(label("No pending tasks.", text, 15));
        for (Task task : order) {
            mainPanel.add(label(position++ + ". " + task.getTitle() + " | " + task.getPriority(), text, 15));
        }
        mainPanel.add(Box.createVerticalGlue());
        refreshPanel();
    }

    private JPanel quadrant(String name, Color color, LinkedList<Task> tasks) {
        JPanel panel = new JPanel();
        panel.setBackground(card);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(label(name, color, 20));
        if (tasks.isEmpty()) panel.add(label("No tasks", text, 15));
        for (Task task : tasks) panel.add(label(task.getTitle(), text, 15));
        return panel;
    }
    // Save changes immediately after a successful task operation.
    private boolean saveData() {
        if (fileManager.saveTasks(manager, filePath)) return true;
        JOptionPane.showMessageDialog(frame, "Unable to save tasks to "
                + new java.io.File(filePath).getAbsolutePath());
        return false;
    }
}
