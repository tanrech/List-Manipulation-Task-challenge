import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class TaskManager {
    private List<String> arrayTasks = new ArrayList<>();
    private LinkedList<String> linkedTasks = new LinkedList<>();

    public void addTask(String task) throws InvalidTaskException {
        if (task == null || task.trim().isEmpty()) {
            throw new InvalidTaskException("Invalid task!");
        }
        arrayTasks.add(task);
        linkedTasks.add(task);
        System.out.println("Task added: " + task);
    }

    public void sortTasks() {
        Collections.sort(arrayTasks);
        Collections.sort(linkedTasks);
        System.out.println("Tasks sorted alphabetically.");
    }

    public int searchTask(String task) {
        return arrayTasks.indexOf(task);
    }

    public void removeTask(String task) {
        if (!arrayTasks.remove(task)) {
            throw new IllegalArgumentException("Task not found!");
        }
        linkedTasks.remove(task);
        System.out.println("Task removed: " + task);
    }

    public String findLongestTask() {
        if (arrayTasks.isEmpty()) {
            throw new IllegalArgumentException("No tasks available");
        }
        String longest = arrayTasks.get(0);
        for (String task : arrayTasks) {
            if (task.length() > longest.length()) {
                longest = task;
            }
        }
        return longest;
    }

    public String getTaskByIndex(int index) {
        return arrayTasks.get(index);
    }

    public void displayTasks() {
        if (arrayTasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("Tasks: " + arrayTasks);
    }
}
