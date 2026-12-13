package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TaskManagerTest {

    // Create a sample task for testing
    private Task createTask(int id) {
        return new Task(
            id,
            "Study CS 2400",
            "Review data structures",
            Status.NOT_STARTED,
            Priority.HIGH,
            null,
            null,
            LocalDate.now().plusDays(2),
            60,
            true,
            true
        );
    }

    // Test adding a task
    @Test
    public void testAddTask() {
        TaskManager manager = new TaskManager();

        assertTrue(manager.addTask(createTask(1)));
        assertEquals(1, manager.getTotalTaskCount());
    }

    // Test duplicate IDs
    @Test
    public void testDuplicateId() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertFalse(manager.addTask(createTask(1)));
        assertEquals(1, manager.getTotalTaskCount());
    }

    // Test searching by ID
    @Test
    public void testSearchTask() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertNotNull(manager.searchTask(1));
        assertNull(manager.searchTask(99));
    }

    // Test searching by title
    @Test
    public void testSearchByTitle() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertEquals(1, manager.searchByTitle("CS 2400").size());
        assertTrue(manager.searchByTitle("Unknown").isEmpty());
    }

    // Test deleting a task
    @Test
    public void testDeleteTask() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertTrue(manager.deleteTask(1));
        assertEquals(0, manager.getTotalTaskCount());
        assertNull(manager.searchTask(1));
    }

    // Test starting a task
    @Test
    public void testStartTask() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));
        manager.startTask(1);

        assertEquals(
            Status.IN_PROGRESS,
            manager.searchTask(1).getStatus()
        );

        assertNotNull(manager.searchTask(1).getStartDate());
    }

    // Test completing a task
    @Test
    public void testCompleteTask() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));
        manager.startTask(1);
        manager.completeTask(1);

        assertEquals(Status.DONE, manager.searchTask(1).getStatus());
        assertEquals(1, manager.getCompletedTaskCount());
        assertNotNull(manager.searchTask(1).getEndDate());
    }

    // Test reopening a task
    @Test
    public void testReopenTask() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));
        manager.startTask(1);
        manager.completeTask(1);
        manager.reopenTask(1);

        assertEquals(
            Status.NOT_STARTED,
            manager.searchTask(1).getStatus()
        );

        assertNull(manager.searchTask(1).getEndDate());
    }

    // Test filtering by priority
    @Test
    public void testFilterByPriority() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertEquals(1, manager.filterByPriority(Priority.HIGH).size());
        assertTrue(manager.filterByPriority(Priority.LOW).isEmpty());
    }

    // Test filtering by status
    @Test
    public void testFilterByStatus() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertEquals(
            1,
            manager.filterByStatus(Status.NOT_STARTED).size()
        );

        assertTrue(manager.filterByStatus(Status.DONE).isEmpty());
    }

    // Test the Eisenhower Matrix
    @Test
    public void testEisenhowerMatrix() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        assertEquals(1, manager.getImpUrgTasks().size());
        assertTrue(manager.getImpNotUrgTasks().isEmpty());
        assertTrue(manager.getNotImpUrgTasks().isEmpty());
        assertTrue(manager.getNotImpNotUrgTasks().isEmpty());

        manager.completeTask(1);

        assertTrue(manager.getImpUrgTasks().isEmpty());
    }

    // Test that the returned list is a separate collection
    @Test
    public void testListCopy() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));

        LinkedList<Task> tasks = manager.getAllTasks();
        tasks.clear();

        assertEquals(1, manager.getTotalTaskCount());
    }

    // Test dashboard statistics
    @Test
    public void testDashboardStatistics() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));
        manager.addTask(createTask(2));

        manager.completeTask(1);

        assertEquals(2, manager.getTotalTaskCount());
        assertEquals(1, manager.getCompletedTaskCount());
        assertEquals(1, manager.getPendingTaskCount());
        assertEquals(50.0, manager.getCompletionPercentage(), 0.001);
    }

    // Test an empty TaskManager
    @Test
    public void testEmptyManager() {
        TaskManager manager = new TaskManager();

        assertEquals(0, manager.getTotalTaskCount());
        assertTrue(manager.getAllTasks().isEmpty());
        assertNull(manager.searchTask(1));
    }

    // Test clearing all tasks
    @Test
    public void testClearAllTasks() {
        TaskManager manager = new TaskManager();

        manager.addTask(createTask(1));
        manager.addTask(createTask(2));

        manager.clearAllTasks();

        assertEquals(0, manager.getTotalTaskCount());
        assertTrue(manager.getAllTasks().isEmpty());
    }
}