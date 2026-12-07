package edu.cpp.cs2400.starter;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedList;

public class TaskSorter {

	// Sort by priority (HIGH > MEDIUM > LOW)
	public LinkedList<Task> sortByPriority(LinkedList<Task> tasks) {
		LinkedList<Task> sortedTasks = new LinkedList<>(tasks);

		// Enum order is LOW, MEDIUM, HIGH, so reverse it to get HIGH first
		sortedTasks.sort(Comparator.comparing(Task::getPriority,
					Comparator.nullsLast(Comparator.<Priority>reverseOrder())));

		return sortedTasks;
	}

	// Sort by due date (earliest first, no due date last)
	public LinkedList<Task> sortByDueDate(LinkedList<Task> tasks) {
		LinkedList<Task> sortedTasks = new LinkedList<>(tasks);

		sortedTasks.sort(Comparator.comparing(Task::getDueDate,
					Comparator.nullsLast(Comparator.<LocalDate>naturalOrder())));

		return sortedTasks;
	}

	// Sort alphabetically by title (ignores case)
	public LinkedList<Task> sortByTitle(LinkedList<Task> tasks) {
		LinkedList<Task> sortedTasks = new LinkedList<>(tasks);

		sortedTasks.sort(Comparator.comparing(Task::getTitle,
					Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)));
		
		return sortedTasks;
	}
}
