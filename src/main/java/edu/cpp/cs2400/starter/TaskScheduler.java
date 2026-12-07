package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class TaskScheduler {

	// Orders tasks by:
	// 1. Higher priority first
	// 2. Earlier due date first (no due date last)
	// 3. Smaller id first
	private final Comparator<Task> taskComparator = Comparator
		.comparing(Task::getPriority, Comparator.nullsLast(Comparator.<Priority>reverseOrder()))
		.thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.<LocalDate>naturalOrder()))
		.thenComparingInt(Task::getId);

	// Builds a priority queue with unfinished tasks
	private PriorityQueue<Task> buildQueue(LinkedList<Task> tasks) {
		PriorityQueue<Task> queue = new PriorityQueue<>(taskComparator);
		for (Task task : tasks) {
			if (task.getStatus() != Status.DONE) {
				queue.add(task);
			}
		}
		return queue;
	}

	// Recommend a next task to work on (null if nothing is left to do)
	public Task recommendNextTask(LinkedList<Task> tasks) {
		return buildQueue(tasks).poll();
	}

	// Recommend unfinished tasks in the order they should be done
	public LinkedList<Task> getRecommendedOrder(LinkedList<Task> tasks) {
		PriorityQueue<Task> queue = buildQueue(tasks);
		LinkedList<Task> recommended = new LinkedList<>();
		while (!queue.isEmpty()) {
			recommended.add(queue.poll());
		}
		return recommended;
	}

	// Available-time planner (greedy):
	// Go through tasks from best to worst and take a task whenever it still fits in the remaining time. estimatedDuration is assumed to be in minutes.
	public LinkedList<Task> planForAvailableTime(LinkedList<Task> tasks, int availableMinutes) {
		PriorityQueue<Task> queue = buildQueue(tasks);
		LinkedList<Task> plan = new LinkedList<>();
		int remainingMinutes = availableMinutes;

		while (!queue.isEmpty()) {
			Task task = queue.poll();
			int duration = task.getEstimatedDuration();

			if (duration >= 0 && duration <= remainingMinutes) {
				plan.add(task);
				remainingMinutes -= duration;
			}
		}
		return plan;
	}
}
