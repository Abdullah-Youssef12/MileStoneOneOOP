package services;

import DAO.SprintDAO;
import entities.sprint.Sprint;
import entities.issues.Issue;

import java.time.LocalDate;

public class SprintService {

    // Add a task, bug, story, or epic to the sprint
    public boolean addItemToSprint(Issue item, Sprint sprint) {
        sprint.getItems().add(item);
        SprintDAO.save(sprint); // update sprint in storage
        return true;
    }

    // Check if sprint is active today
    public boolean isSprintActive(Sprint sprint) {
        LocalDate today = LocalDate.now();
        return (today.isEqual(sprint.getStartDate()) || today.isAfter(sprint.getStartDate()))
                && (today.isEqual(sprint.getEndDate()) || today.isBefore(sprint.getEndDate()));
    }

    // Return number of items in sprint
    public int getSprintItemCount(Sprint sprint) {
        return sprint.getItems().size();
    }
}

