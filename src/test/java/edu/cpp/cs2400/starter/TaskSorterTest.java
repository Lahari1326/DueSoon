package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TaskSorterTest {

    private TaskSorter sorter = new TaskSorter();

    private Task createTask(int id, String title,
                            Priority priority, LocalDate dueDate) {

        return new Task(
            id, title, "Sample task",
            Status.NOT_STARTED, priority,
            null, null, dueDate,
            60, true, false
        );
    }

    // Test sorting by priority
    @Test
    public void testSortByPriority() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, "Task A", Priority.LOW, null));
        tasks.add(createTask(2, "Task B", Priority.HIGH, null));
        tasks.add(createTask(3, "Task C", Priority.MEDIUM, null));

        LinkedList<Task> sorted = sorter.sortByPriority(tasks);

        assertEquals(Priority.HIGH, sorted.get(0).getPriority());
        assertEquals(Priority.MEDIUM, sorted.get(1).getPriority());
        assertEquals(Priority.LOW, sorted.get(2).getPriority());
    }

    // Test sorting by deadline
    @Test
    public void testSortByDueDate() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, "Task A", Priority.HIGH,
            LocalDate.now().plusDays(5)));

        tasks.add(createTask(2, "Task B", Priority.HIGH,
            LocalDate.now().plusDays(1)));

        tasks.add(createTask(3, "Task C", Priority.HIGH, null));

        LinkedList<Task> sorted = sorter.sortByDueDate(tasks);

        assertEquals(2, sorted.get(0).getId());
        assertEquals(1, sorted.get(1).getId());
        assertNull(sorted.get(2).getDueDate());
    }

    // Test alphabetical sorting
    @Test
    public void testSortByTitle() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, "Zebra", Priority.LOW, null));
        tasks.add(createTask(2, "Apple", Priority.LOW, null));
        tasks.add(createTask(3, "Biology", Priority.LOW, null));

        LinkedList<Task> sorted = sorter.sortByTitle(tasks);

        assertEquals("Apple", sorted.get(0).getTitle());
        assertEquals("Biology", sorted.get(1).getTitle());
        assertEquals("Zebra", sorted.get(2).getTitle());
    }

    // Test an empty list
    @Test
    public void testEmptyList() {

        LinkedList<Task> tasks = new LinkedList<>();

        assertTrue(sorter.sortByPriority(tasks).isEmpty());
        assertTrue(sorter.sortByDueDate(tasks).isEmpty());
        assertTrue(sorter.sortByTitle(tasks).isEmpty());
    }

    // Test a single task
    @Test
    public void testSingleTask() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, "Study", Priority.HIGH, null));

        assertEquals(1, sorter.sortByPriority(tasks).size());
        assertEquals(1, sorter.sortByTitle(tasks).getFirst().getId());
    }

    // Check that sorting does not modify the original list
    @Test
    public void testOriginalList() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, "Zebra", Priority.LOW, null));
        tasks.add(createTask(2, "Apple", Priority.HIGH, null));

        sorter.sortByPriority(tasks);
        sorter.sortByTitle(tasks);

        assertEquals(1, tasks.getFirst().getId());
        assertEquals(2, tasks.getLast().getId());
    }
}