
import java.util.*;

public class Main {

    static LinkedHashMap<String, ArrayList<String>> graph =
        new LinkedHashMap<>();

    static LinkedHashMap<String, Integer> indegree =
        new LinkedHashMap<>();

    static Scanner sc = new Scanner(System.in);

    static String normalize(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }

    static void addTask() {
        System.out.print("Enter task name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Task name cannot be empty!");
            return;
        }

        String key = normalize(name);

        if (graph.containsKey(key)) {
            System.out.println("Task already exists!");
            return;
        }

        graph.put(key, new ArrayList<>());
        indegree.put(key, 0);

        System.out.println("Task added successfully!");
    }

    static void addDependency() {
        System.out.print("Enter prerequisite task: ");
        String prerequisite = normalize(sc.nextLine());

        System.out.print("Enter dependent task: ");
        String dependent = normalize(sc.nextLine());

        if (!graph.containsKey(prerequisite) ||
            !graph.containsKey(dependent)) {
            System.out.println("One or both tasks do not exist!");
            return;
        }

        if (prerequisite.equals(dependent)) {
            System.out.println("A task cannot depend on itself!");
            return;
        }

        if (graph.get(prerequisite).contains(dependent)) {
            System.out.println("Dependency already exists!");
            return;
        }

        graph.get(prerequisite).add(dependent);

        indegree.put(
            dependent,
            indegree.get(dependent) + 1
        );

        System.out.println("Dependency added successfully!");
    }

    static void viewTasks() {
        System.out.println("\n===== PROJECT TASKS =====");

        if (graph.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (String task : graph.keySet()) {
            System.out.println("Task: " + task);

            if (graph.get(task).isEmpty()) {
                System.out.println("  No dependent tasks");
            } else {
                System.out.println(
                    "  Next tasks: " + graph.get(task)
                );
            }
        }
    }

    static void generateSchedule() {
        if (graph.isEmpty()) {
            System.out.println("No tasks available!");
            return;
        }

        HashMap<String, Integer> degree = new HashMap<>(indegree);

        Queue<String> queue = new ArrayDeque<>();

        for (String task : graph.keySet()) {
            if (degree.get(task) == 0) {
                queue.add(task);
            }
        }

        ArrayList<String> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            String current = queue.poll();

            order.add(current);

            for (String next : graph.get(current)) {
                int updated = degree.get(next) - 1;

                degree.put(next, updated);

                if (updated == 0) {
                    queue.add(next);
                }
            }
        }

        System.out.println("\n===== PROJECT EXECUTION ORDER =====");

        if (order.size() != graph.size()) {
            System.out.println(
                "Cycle detected! Valid execution order is not possible."
            );
            return;
        }

        for (int i = 0; i < order.size(); i++) {
            System.out.println(
                (i + 1) + ". " + order.get(i)
            );
        }

        System.out.println("\nAll dependencies are satisfied!");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== PROJECT SCHEDULER =====");
            System.out.println("1. Add Task");
            System.out.println("2. Add Dependency");
            System.out.println("3. View Tasks");
            System.out.println("4. Generate Execution Order");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    addDependency();
                    break;

                case 3:
                    viewTasks();
                    break;

                case 4:
                    generateSchedule();
                    break;

                case 5:
                    System.out.println("Exiting scheduler...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
