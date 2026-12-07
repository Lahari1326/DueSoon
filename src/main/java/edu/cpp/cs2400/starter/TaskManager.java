package edu.cpp.cs2400.starter;
import java.time.LocalDate;
import java.util.LinkedList;

public class TaskManager {

    private final LinkedList<Task> tasks = new LinkedList<>();
    // Add task, Search Task based on id, Delete Task based on id, get All Tasks, clear All Tasks
    // Update task, Complete Task, Reopen Task, Start Task - 9 

    // Add a new task
    public boolean addTask(Task task) {
        if (task == null || task.getTitle() == null ||
    task.getTitle().isBlank()) {
    return false;
}
        for (Task existingTask : tasks) {
            if (existingTask.getId() == task.getId()) {
            return false;
        }
    }
    tasks.add(task);
    return true;
}
     // Search for task id and if found, return the id
    public Task searchTask(int id) {
        for (Task existingTask: tasks) {
            if (existingTask.getId() == id) {
                return existingTask;
        }
        }
        return null;
}
      // Delete task based on id
    public boolean deleteTask(int id) {
        for (Task existingTask : tasks) {
            if (existingTask.getId() == id) {
            tasks.remove(existingTask);
            return true;
        }
    }
    return false;
        }
    
    
    // Get all the tasks in our LinkedList
    public LinkedList<Task> getAllTasks() {
        return new LinkedList<>(tasks);
}

    // Clears all existing tasks
    public void clearAllTasks() {
        tasks.clear();
}
    // Updating the details of the task
    public boolean updateTask(Task task) {
        Task existingTask = searchTask(task.getId());
        if (existingTask == null) {
    return false;
}
 existingTask.setTitle(task.getTitle());
 existingTask.setDescription(task.getDescription());
 existingTask.setStatus(task.getStatus());
 existingTask.setPriority(task.getPriority());
 existingTask.setStartDate(task.getStartDate());
 existingTask.setEndDate(task.getEndDate());
 existingTask.setDueDate(task.getDueDate());
 existingTask.setEstimatedDuration(task.getEstimatedDuration());
 existingTask.setImportance(task.isImportant());
 existingTask.setUrgency(task.isUrgent());
 return true;
    }
    
    // Completed task? Change status to done and update the end date!
    public boolean completeTask(int id) {
        Task existingTask = searchTask(id);
        if (existingTask == null) {
    return false;
    }
    existingTask.setStatus(Status.DONE);
    existingTask.setEndDate(LocalDate.now());
    return true;
}
    // Reopen a task which was already done
    public boolean reopenTask(int id) {
        Task existingTask = searchTask(id);
        if (existingTask == null) {
    return false;
    }
    existingTask.setStatus(Status.NOT_STARTED);
    existingTask.setEndDate(null);
    return true;
}

    // Start a task 
    public boolean startTask(int id) {
        Task existingTask = searchTask(id);
        if (existingTask == null) {
    return false;
    }
    existingTask.setStatus(Status.IN_PROGRESS);
    existingTask.setStartDate(LocalDate.now());
    return true;
}

    // Filtering and Searching - Title, Description, Status, Date, Priority, Tag, Get Overdue 
       
    // Search based on title
    public LinkedList<Task> searchByTitle(String keyword) {
        LinkedList<Task> matchingTasks = new LinkedList<>();       
        for (Task existingTask : tasks) {
            String title = existingTask.getTitle();
            if ((title.toLowerCase()).contains(keyword.toLowerCase())) {
                matchingTasks.add(existingTask);
            }            
        }
        return matchingTasks;
}
     // Search based on description
    public LinkedList<Task> searchByDescription(String keyword) {
        LinkedList<Task> matchingTasks = new LinkedList<>();       
        for (Task existingTask : tasks) {
            String description = existingTask.getDescription();
            if (description != null &&
    description.toLowerCase().contains(keyword.toLowerCase()))  {
                matchingTasks.add(existingTask);
            }            
        }
    return matchingTasks;
}
    
    // Filter based on Status
    public LinkedList<Task> filterByStatus(Status keyword) {
        LinkedList<Task> matchingTasks = new LinkedList<>();       
        for (Task existingTask : tasks) {
            Status status = existingTask.getStatus();
            if (status == keyword) {
                matchingTasks.add(existingTask);
            }            
        }
        return matchingTasks;
}

    public LinkedList<Task> filterByPriority(Priority keyword) {
        LinkedList<Task> matchingTasks = new LinkedList<>();       
        for (Task existingTask : tasks) {
            Priority priority = existingTask.getPriority();
            if (priority == keyword) {
                matchingTasks.add(existingTask);
            }            
        }
        return matchingTasks;
}
        // Filter tasks by start date, end date or due date
    public LinkedList<Task> filterByDateRange(DateType dateType, LocalDate fromDate, LocalDate toDate) {
        LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        LocalDate date = null;

        if (dateType == DateType.START_DATE) {
            date = existingTask.getStartDate();
        }
        else if (dateType == DateType.END_DATE) {
            date = existingTask.getEndDate();
        }
        else if (dateType == DateType.DUE_DATE) {
            date = existingTask.getDueDate();
        }

        if (date != null) {
            if (!date.isBefore(fromDate) && !date.isAfter(toDate)) {
                matchingTasks.add(existingTask);
            }
        }
    }

    return matchingTasks;
}

      // Filter tasks by tag
public LinkedList<Task> filterByTag(String tag) {
    LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        if (existingTask.getTags().contains(tag)) {
            matchingTasks.add(existingTask);
        }
    }

    return matchingTasks;
}
    // Get all unfinished tasks whose deadlines have passed
public LinkedList<Task> getOverdueTasks() {
    LinkedList<Task> matchingTasks = new LinkedList<>();
    for (Task existingTask : tasks) {
        if (existingTask.getStatus() != Status.DONE &&
            existingTask.getDueDate() != null &&
            existingTask.getDueDate().isBefore(LocalDate.now())) {

            matchingTasks.add(existingTask);
        }
    }
    return matchingTasks;
}
    // Eisenhower Matrix - IU, NIU, INU, NINU
    // Important and Urgent 
    public LinkedList<Task> getImpUrgTasks() {
    LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        if (existingTask.isImportant() == true &&
            existingTask.isUrgent() == true &&
            existingTask.getStatus() != Status.DONE) {

            matchingTasks.add(existingTask);
        }
    }

    return matchingTasks;
}
    // Important but not Urgent 
    public LinkedList<Task> getImpNotUrgTasks() {
    LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        if (existingTask.isImportant() == true &&
            existingTask.isUrgent() == false &&
            existingTask.getStatus() != Status.DONE) {

            matchingTasks.add(existingTask);
        }
    }

    return matchingTasks;
}
    // Not Important, Urgent 
    public LinkedList<Task> getNotImpUrgTasks() {
    LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        if (existingTask.isImportant() == false &&
            existingTask.isUrgent() == true &&
            existingTask.getStatus() != Status.DONE) {

            matchingTasks.add(existingTask);
        }
    }

    return matchingTasks;
}
    // Not Important, Not Urgent 

public LinkedList<Task> getNotImpNotUrgTasks() {
    LinkedList<Task> matchingTasks = new LinkedList<>();

    for (Task existingTask : tasks) {
        if (existingTask.isImportant() == false &&
            existingTask.isUrgent() == false &&
            existingTask.getStatus() != Status.DONE) {

            matchingTasks.add(existingTask);
        }
    }

    return matchingTasks;
}

  public int getTotalTaskCount() {
    return tasks.size();
}
  public int getCompletedTaskCount() {
    return filterByStatus(Status.DONE).size();
}

  public int getPendingTaskCount() {
    return getTotalTaskCount() - getCompletedTaskCount();
}
  public int getOverdueTaskCount() {
    return getOverdueTasks().size();
}
  public double getCompletionPercentage() {
    if (getTotalTaskCount() == 0) {
        return 0.0;
    }

    return (getCompletedTaskCount() * 100.0) / getTotalTaskCount();
}
  
  public double getInProgressPercentage() {
    if (getTotalTaskCount() == 0) {
        return 0.0;
    }

    return (filterByStatus(Status.IN_PROGRESS).size() * 100.0) / getTotalTaskCount();
}

  public double getNotStartedPercentage() {
    if (getTotalTaskCount() == 0) {
        return 0.0;
    }

    return (filterByStatus(Status.NOT_STARTED).size() * 100.0) / getTotalTaskCount();
}

}