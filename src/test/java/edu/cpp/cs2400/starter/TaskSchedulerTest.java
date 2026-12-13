package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class TaskSchedulerTest {

    private TaskScheduler scheduler = new TaskScheduler();

    private Task createTask(int id, Priority priority,
                            int duration, Status status,
                            LocalDate dueDate) {

        return new Task(
            id, "Task " + id, "Sample task",
            status, priority,
            null, null, dueDate,
            duration, true, false
        );
    }

    // Test recommendation by priority
    @Test
    public void testRecommendNextTask() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.LOW, 30,
            Status.NOT_STARTED, null));

        tasks.add(createTask(2, Priority.HIGH, 60,
            Status.NOT_STARTED, null));

        assertEquals(2, scheduler.recommendNextTask(tasks).getId());
    }

    // Test recommendation by deadline
    @Test
    public void testEarlierDeadline() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 60,
            Status.NOT_STARTED, LocalDate.now().plusDays(5)));

        tasks.add(createTask(2, Priority.HIGH, 60,
            Status.NOT_STARTED, LocalDate.now().plusDays(1)));

        assertEquals(2, scheduler.recommendNextTask(tasks).getId());
    }

    // Test that completed tasks are excluded
    @Test
    public void testExcludeCompletedTasks() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 60,
            Status.DONE, null));

        tasks.add(createTask(2, Priority.LOW, 30,
            Status.NOT_STARTED, null));

        assertEquals(2, scheduler.recommendNextTask(tasks).getId());
        assertEquals(1, scheduler.getRecommendedOrder(tasks).size());
    }

    // Test an empty task collection
    @Test
    public void testEmptyList() {

        LinkedList<Task> tasks = new LinkedList<>();

        assertNull(scheduler.recommendNextTask(tasks));
        assertTrue(scheduler.getRecommendedOrder(tasks).isEmpty());
    }

    // Test when all tasks are completed
    @Test
    public void testAllCompleted() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 60,
            Status.DONE, null));

        assertNull(scheduler.recommendNextTask(tasks));
    }

    // Test the recommended task order
    @Test
    public void testRecommendedOrder() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.LOW, 30,
            Status.NOT_STARTED, null));

        tasks.add(createTask(2, Priority.HIGH, 60,
            Status.NOT_STARTED, null));

        tasks.add(createTask(3, Priority.MEDIUM, 45,
            Status.NOT_STARTED, null));

        LinkedList<Task> result = scheduler.getRecommendedOrder(tasks);

        assertEquals(2, result.get(0).getId());
        assertEquals(3, result.get(1).getId());
        assertEquals(1, result.get(2).getId());
    }

    // Test the greedy available-time planner
    @Test
    public void testAvailableTimePlanner() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 60,
            Status.NOT_STARTED, null));

        tasks.add(createTask(2, Priority.HIGH, 90,
            Status.NOT_STARTED, null));

        tasks.add(createTask(3, Priority.MEDIUM, 45,
            Status.NOT_STARTED, null));

        tasks.add(createTask(4, Priority.LOW, 30,
            Status.NOT_STARTED, null));

        LinkedList<Task> plan =
            scheduler.planForAvailableTime(tasks, 120);

        int totalDuration = 0;

        for (Task task : plan) {
            totalDuration += task.getEstimatedDuration();
        }

        assertEquals(2, plan.size());
        assertEquals(105, totalDuration);
        assertEquals(15, 120 - totalDuration);
    }

    // Test a task that fits exactly
    @Test
    public void testExactTime() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 60,
            Status.NOT_STARTED, null));

        assertEquals(
            1,
            scheduler.planForAvailableTime(tasks, 60).size()
        );
    }

    // Test when no task fits
    @Test
    public void testNoTaskFits() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 120,
            Status.NOT_STARTED, null));

        assertTrue(
            scheduler.planForAvailableTime(tasks, 30).isEmpty()
        );
    }

    // Test that completed tasks are not included in the plan
    @Test
    public void testPlannerExcludesCompletedTasks() {

        LinkedList<Task> tasks = new LinkedList<>();

        tasks.add(createTask(1, Priority.HIGH, 30,
            Status.DONE, null));

        tasks.add(createTask(2, Priority.LOW, 30,
            Status.NOT_STARTED, null));

        LinkedList<Task> plan =
            scheduler.planForAvailableTime(tasks, 120);

        assertEquals(1, plan.size());
        assertEquals(2, plan.getFirst().getId());
    }
}