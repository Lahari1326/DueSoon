package edu.cpp.cs2400.starter;

import java.util.LinkedList;

public class TaskSorter {

	// Sorting type identifiers
	private static final int BY_PRIORITY = 1;
	private static final int BY_DUE_DATE = 2;
	private static final int BY_TITLE = 3;

	// Sort by priority (HIGH > MEDIUM > LOW)
	public LinkedList<Task> sortByPriority(LinkedList<Task> tasks) {
		return mergeSort(tasks, BY_PRIORITY);
	}

	// Sort by due date (earliest first, no due date last)
	public LinkedList<Task> sortByDueDate(LinkedList<Task> tasks) {
		return mergeSort(tasks, BY_DUE_DATE);
	}

	// Sort alphabetically by title (ignores case)
	public LinkedList<Task> sortByTitle(LinkedList<Task> tasks) {
		return mergeSort(tasks, BY_TITLE);
	}

	// Merge sort (split array in half, sort each half, merge halves)
	private LinkedList<Task> mergeSort(LinkedList<Task> tasks, int sortType) {
		Task[] array = tasks.toArray(new Task[0]);
		Task[] temp = new Task[array.length];

		splitAndSort(array, temp, 0, array.length - 1, sortType);

		LinkedList<Task> sortedTasks = new LinkedList<>();
		for (Task task : array) {
			sortedTasks.add(task);
		}
		return sortedTasks;
	}

	// Recursively splits array[left..right] in half and sorts each half
	private void splitAndSort(Task[] array, Task[] temp, int left, int right, int sortType) {
		if (left >= right) {
			return; // 0 or 1 element is already sorted
		}

		int mid = (left + right) / 2;
		splitAndSort(array, temp, left, mid, sortType);        // sort left half
		splitAndSort(array, temp, mid + 1, right, sortType);   // sort right half
		merge(array, temp, left, mid, right, sortType);        // combine
	}

	// Merges two sorted halves, array[left..mid] and array[mid+1..right]
	private void merge(Task[] array, Task[] temp, int left, int mid, int right, int sortType) {
		int i = left;      // position in left half
		int j = mid + 1;   // position in right half
		int k = left;      // position in temp

		// "<= 0" takes from the left when a tie occurs
		while (i <= mid && j <= right) {
			if (compare(array[i], array[j], sortType) <= 0) {
				temp[k++] = array[i++];
			} else {
				temp[k++] = array[j++];
			}
		}

		while (i <= mid) {
			temp[k++] = array[i++];
		}
		while (j <= right) {
			temp[k++] = array[j++];
		}

		// Copy merged result back into original array
		for (k = left; k <= right; k++) {
			array[k] = temp[k];
		}
	}

	// Returns negative if a should come first, positive if b should come first, 0 if tied
	private int compare(Task a, Task b, int sortType) {
		if (sortType == BY_PRIORITY) {
			return comparePriority(a.getPriority(), b.getPriority());
		} else if (sortType == BY_DUE_DATE) {
			return compareDueDate(a, b);
		} else {
			return compareTitle(a.getTitle(), b.getTitle());
		}
	}

	// HIGH has the biggest ordinal (LOW=0, MEDIUM=1, HIGH=2), so bigger goes first
	private int comparePriority(Priority a, Priority b) {
		if (a == null && b == null) return 0;
		if (a == null) return 1;   // missing priority goes last
		if (b == null) return -1;
		return b.ordinal() - a.ordinal();
	}

	private int compareDueDate(Task a, Task b) {
		if (a.getDueDate() == null && b.getDueDate() == null) return 0;
		if (a.getDueDate() == null) return 1;   // no deadline goes last
		if (b.getDueDate() == null) return -1;
		return a.getDueDate().compareTo(b.getDueDate());
	}

	private int compareTitle(String a, String b) {
		if (a == null && b == null) return 0;
		if (a == null) return 1;
		if (b == null) return -1;
		return a.compareToIgnoreCase(b);
	}
}
