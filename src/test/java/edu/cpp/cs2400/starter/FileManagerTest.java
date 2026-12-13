package edu.cpp.cs2400.starter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class FileManagerTest {

    @TempDir
    Path tempDirectory;

    private FileManager fileManager = new FileManager();

    private Task createTask(int id) {

        Task task = new Task(
            id,
            "Study CS 2400",
            "Review algorithms",
            Status.NOT_STARTED,
            Priority.HIGH,
            null,
            null,
            LocalDate.now().plusDays(2),
            60,
            true,
            false
        );

        task.addTag("School");
        task.addTag("Computer Science");

        return task;
    }

    // Test saving tasks
    @Test
    public void testSaveTasks() {

        TaskManager manager = new TaskManager();
        manager.addTask(createTask(1));

        Path file = tempDirectory.resolve("tasks.csv");

        assertTrue(fileManager.saveTasks(manager, file.toString()));
        assertTrue(Files.exists(file));
    }

    // Test saving and loading tasks
    @Test
    public void testSaveAndLoad() {

        TaskManager original = new TaskManager();
        original.addTask(createTask(1));

        Path file = tempDirectory.resolve("tasks.csv");

        assertTrue(fileManager.saveTasks(original, file.toString()));

        TaskManager loaded = new TaskManager();

        assertEquals(1, fileManager.loadTasks(loaded, file.toString()));

        Task task = loaded.searchTask(1);

        assertNotNull(task);
        assertEquals("Study CS 2400", task.getTitle());
        assertEquals("Review algorithms", task.getDescription());
        assertEquals(Priority.HIGH, task.getPriority());
        assertEquals(Status.NOT_STARTED, task.getStatus());
        assertEquals(60, task.getEstimatedDuration());
        assertTrue(task.isImportant());
        assertFalse(task.isUrgent());
        assertEquals(original.searchTask(1).getDueDate(), task.getDueDate());
        assertNull(task.getStartDate());
        assertNull(task.getEndDate());
    }

    // Test that tags are preserved
    @Test
    public void testTags() {

        TaskManager manager = new TaskManager();
        manager.addTask(createTask(1));

        Path file = tempDirectory.resolve("tasks.csv");

        assertTrue(fileManager.saveTasks(manager, file.toString()));

        TaskManager loaded = new TaskManager();

        fileManager.loadTasks(loaded, file.toString());

        Task task = loaded.searchTask(1);

        assertNotNull(task);
        assertTrue(task.getTags().contains("School"));
        assertTrue(task.getTags().contains("Computer Science"));
    }

    // Test a missing CSV file
    @Test
    public void testMissingFile() {

        TaskManager manager = new TaskManager();

        Path file = tempDirectory.resolve("missing.csv");

        assertEquals(0, fileManager.loadTasks(manager, file.toString()));
        assertEquals(0, manager.getTotalTaskCount());
    }

    // Test duplicate IDs while loading
    @Test
    public void testDuplicateIds() {

        TaskManager manager = new TaskManager();
        manager.addTask(createTask(1));

        Path file = tempDirectory.resolve("tasks.csv");

        assertTrue(fileManager.saveTasks(manager, file.toString()));

        assertEquals(0, fileManager.loadTasks(manager, file.toString()));
        assertEquals(1, manager.getTotalTaskCount());
    }

    // Test saving an empty task collection
    @Test
    public void testEmptyCollection() {

        TaskManager manager = new TaskManager();

        Path file = tempDirectory.resolve("empty.csv");

        assertTrue(fileManager.saveTasks(manager, file.toString()));

        TaskManager loaded = new TaskManager();

        assertEquals(0, fileManager.loadTasks(loaded, file.toString()));
    }

    // Test CSV fields containing commas and quotation marks
    @Test
    public void testSpecialCharacters() {

        TaskManager manager = new TaskManager();

        Task task = new Task(
            1,
            "Read Chapters 3, 4",
            "Review \"Merge Sort\"",
            Status.NOT_STARTED,
            Priority.HIGH,
            null, null, null,
            60, true, false
        );

        manager.addTask(task);

        Path file = tempDirectory.resolve("special.csv");

        assertTrue(fileManager.saveTasks(manager, file.toString()));

        TaskManager loaded = new TaskManager();

        fileManager.loadTasks(loaded, file.toString());

        assertNotNull(loaded.searchTask(1));

        assertEquals(
            "Read Chapters 3, 4",
            loaded.searchTask(1).getTitle()
        );

        assertEquals(
            "Review \"Merge Sort\"",
            loaded.searchTask(1).getDescription()
        );
    }
}