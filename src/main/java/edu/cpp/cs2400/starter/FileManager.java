package edu.cpp.cs2400.starter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.LinkedList;

// Saves tasks to a CSV file and loads them back.
//
// Each task is one line with 12 columns:
// id,title,description,status,priority,startDate,endDate,dueDate,estimatedDuration,important,urgent,tags
//
// - Dates are saved like 2026-12-10. A missing date is saved as an empty column.
// - Tags are joined with ";" in one column, like: school;math
// - If a title or description has a comma or quote in it, the column is
//   wrapped in quotes so the comma doesn't break the line apart.
public class FileManager {

    private static final String HEADER =
            "id,title,description,status,priority,startDate,endDate,dueDate,estimatedDuration,important,urgent,tags";

    private static final int NUM_COLUMNS = 12;

    // ===================== SAVING =====================

    // Saves every task in the TaskManager to the file.
    // Returns true if it worked, false if the file couldn't be written.
    // Time: O(n) for n tasks.  Space: O(n) for the copy of the task list.
    public boolean saveTasks(TaskManager manager, String filePath) {
        LinkedList<Task> tasks = manager.getAllTasks();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(HEADER);
            writer.newLine();

            for (Task task : tasks) {
                writer.write(taskToLine(task));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Could not save tasks: " + e.getMessage());
            return false;
        }
    }

    // Turns one task into one CSV line
    private String taskToLine(Task task) {
        // Join the tags together with ";"
        String tags = "";
        for (String tag : task.getTags()) {
            if (!tags.isEmpty()) {
                tags = tags + ";";
            }
            tags = tags + tag;
        }

        return task.getId() + ","
                + escape(task.getTitle()) + ","
                + escape(task.getDescription()) + ","
                + task.getStatus() + ","
                + task.getPriority() + ","
                + dateToString(task.getStartDate()) + ","
                + dateToString(task.getEndDate()) + ","
                + dateToString(task.getDueDate()) + ","
                + task.getEstimatedDuration() + ","
                + task.isImportant() + ","
                + task.isUrgent() + ","
                + escape(tags);
    }

    // If the text has a comma, quote, or new line, wrap it in quotes.
    // Any quote inside the text is doubled ("") so we can tell it apart from the wrapping quotes.
    private String escape(String text) {
        if (text == null) {
            return "";
        }
        // Replace new lines with spaces so every task stays on one line
        text = text.replace("\r", " ").replace("\n", " ");

        if (text.contains(",") || text.contains("\"")) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }

    private String dateToString(LocalDate date) {
        if (date == null) {
            return "";
        }
        return date.toString();
    }

    // ===================== LOADING =====================

    // Loads tasks from the file into the TaskManager.
    // Returns how many tasks were loaded.
    // - If the file doesn't exist yet, returns 0 (this is normal the first time the app runs).
    // - If a line is broken or has bad data, that line is skipped and the rest still load.
    // - A task whose id already exists in the TaskManager is skipped (addTask returns false).
    // Time: O(n^2) for n tasks, because TaskManager.addTask checks every existing id
    //       before adding (O(n) per add). Reading the file itself is O(n).
    // Space: O(n)
    public int loadTasks(TaskManager manager, String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return 0;
        }

        int loadedCount = 0;
        int lineNumber = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();

            while (line != null) {
                lineNumber++;

                // Skip the header row and empty lines
                if (lineNumber == 1 && line.startsWith("id,")) {
                    line = reader.readLine();
                    continue;
                }
                if (line.isBlank()) {
                    line = reader.readLine();
                    continue;
                }

                Task task = lineToTask(line);
                if (task == null) {
                    System.out.println("Skipping invalid record on line " + lineNumber);
                } else if (manager.addTask(task)) {
                    loadedCount++;
                } else {
                    System.out.println("Skipping duplicate or invalid task on line " + lineNumber);
                }

                line = reader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Could not read tasks: " + e.getMessage());
        }

        return loadedCount;
    }

    // Turns one CSV line back into a Task.
    // Returns null if the line is not valid, instead of crashing.
    private Task lineToTask(String line) {
        LinkedList<String> columns = splitLine(line);
        if (columns.size() != NUM_COLUMNS) {
            return null;
        }

        try {
            int id = Integer.parseInt(columns.get(0).trim());
            String title = columns.get(1);
            String description = columns.get(2);
            Status status = Status.valueOf(columns.get(3).trim());
            Priority priority = Priority.valueOf(columns.get(4).trim());
            LocalDate startDate = stringToDate(columns.get(5));
            LocalDate endDate = stringToDate(columns.get(6));
            LocalDate dueDate = stringToDate(columns.get(7));
            int estimatedDuration = Integer.parseInt(columns.get(8).trim());
            boolean important = Boolean.parseBoolean(columns.get(9).trim());
            boolean urgent = Boolean.parseBoolean(columns.get(10).trim());
            String tags = columns.get(11);

            Task task = new Task(id, title, description, status, priority,
                    startDate, endDate, dueDate, estimatedDuration, important, urgent);

            // The Task constructor doesn't take tags, so add them one by one
            if (!tags.isEmpty()) {
                String[] tagList = tags.split(";");
                for (String tag : tagList) {
                    if (!tag.isBlank()) {
                        task.addTag(tag.trim());
                    }
                }
            }
            return task;

        } catch (Exception e) {
            // Bad number, bad date, or unknown Status/Priority name
            return null;
        }
    }

    // An empty column means there was no date
    private LocalDate stringToDate(String text) {
        if (text.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(text.trim());
    }

    // Splits a CSV line into columns.
    // We can't just use line.split(",") because a title like "Read ch. 3, 4"
    // has a comma inside quotes that should NOT split the column.
    // Goes through the line one character at a time: O(length of line).
    private LinkedList<String> splitLine(String line) {
        LinkedList<String> columns = new LinkedList<>();
        String current = "";
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (insideQuotes) {
                if (c == '"') {
                    // Two quotes in a row ("") means one real quote character
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current = current + '"';
                        i++;
                    } else {
                        insideQuotes = false; // closing quote
                    }
                } else {
                    current = current + c;
                }
            } else {
                if (c == '"') {
                    insideQuotes = true; // opening quote
                } else if (c == ',') {
                    columns.add(current); // end of this column
                    current = "";
                } else {
                    current = current + c;
                }
            }
        }
        columns.add(current); // the last column
        return columns;
    }
}
