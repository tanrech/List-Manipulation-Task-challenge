//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        try {
            manager.addTask("Do homework");
            manager.addTask("Clean room");
            manager.addTask("Study Java");
            manager.addTask("");
        } catch (InvalidTaskException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Add operation completed.");
        }

        manager.displayTasks();

        try {
            manager.sortTasks();
            manager.displayTasks();

            int index = manager.searchTask("Clean room");
            if (index != -1) {
                System.out.println("Task found at index: " + index);
            } else {
                System.out.println("Task not found.");
            }

            System.out.println("Longest task: " + manager.findLongestTask());

            System.out.println("Task at index 1: " + manager.getTaskByIndex(1));

            manager.removeTask("Study Java");
            manager.displayTasks();

            System.out.println("Trying invalid index...");
            System.out.println(manager.getTaskByIndex(10));

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}