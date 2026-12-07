package edu.cpp.cs2400.starter;
import java.time.LocalDate;
import java.util.LinkedList;

public class Task {
    private int id;
    private String title;
    private String description;
    private LinkedList<String> tags = new LinkedList<>();
    private Status status;
    private Priority priority;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate dueDate;
    private int estimatedDuration;
    private boolean important;
    private boolean urgency;

public Task(int id, String title, String description, Status status, Priority priority, 
    LocalDate startDate, LocalDate endDate, LocalDate dueDate, 
    int estimatedDuration, boolean important, boolean urgency
 ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.status = status;
    this.priority = priority;
    this.startDate = startDate;
    this.endDate = endDate;
    this.dueDate = dueDate;
    this.estimatedDuration = estimatedDuration;
    this.important = important;
    this.urgency = urgency;
 }
    // Getter methods for our 11 attributes

 public final int getId() { // Fixing the id for our task 
    return id;
}
 public String getTitle() {
    return title;
}

public String getDescription() {
    return description;
}

public Status getStatus() {
    return status;
}

public Priority getPriority() {
    return priority;
}

public LocalDate getStartDate() {
    return startDate;
}

public LocalDate getEndDate() {
    return endDate;
}

public LocalDate getDueDate() {
    return dueDate;
}

public int getEstimatedDuration() {
    return estimatedDuration;
}

public boolean isImportant() {
    return important;
}

public boolean isUrgent() {
    return urgency;
}

// Setter methods for our 10 attributes
// Excluding setId because we are not going to change the id once it is assigned.
public void setTitle(String title) {
    this.title = title;
}

public void setDescription(String description) {
    this.description = description;
}

public void setStatus(Status status) {
    this.status = status;
}

public void setPriority(Priority priority) {
    this.priority = priority;
}


public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
}

public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
}

public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
}

public void setEstimatedDuration(int estimatedDuration) {
    this.estimatedDuration = estimatedDuration;
}

public void setImportance(boolean important ) {
    this.important = important;
}

public void setUrgency(boolean urgency) {
    this.urgency = urgency;
}

public LinkedList<String> getTags() {
    return new LinkedList<>(tags);
}

public void addTag(String tag) {
    if (!tags.contains(tag)) {
        tags.add(tag);
    }
}

public void removeTag(String tag) {
    tags.remove(tag);
}

}

