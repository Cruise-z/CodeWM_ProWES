import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == 1).findFirst().orElseThrow();
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("work,urgent", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(task -> task.id == 2).findFirst().orElseThrow();
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals(null, taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id1, "Task A Edited", 4, "2024-01-11", "Updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView editedTask = tasks.get(0);
        assertEquals("Task A Edited", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-01-11", editedTask.dueIso);
        assertEquals("updated,work", editedTask.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);
        assertEquals("Task B", remainingTask.title);
    }

    @Test
    void testSetTaskCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView completedTask = tasks.stream().filter(task -> task.id == 1).findFirst().orElseThrow();
        assertEquals(true, completedTask.completed);
    }

    @Test
    void testFilterTasksByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    void testFilterTasksByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> noMatchTasks = api.list(null, null, null, "nonexistent", null, null, null);
        assertEquals(0, noMatchTasks.size());
    }

    @Test
    void testFilterTasksByPriority() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        List<Main.TaskView> mediumLowPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, mediumLowPriorityTasks.size());

        List<Main.TaskView> noMatchPriorityTasks = api.list(null, 6, 7, null, null, null, null);
        assertEquals(0, noMatchPriorityTasks.size());
    }

    @Test
    void testFilterTasksByDueDate() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-12", "Home");

        List<Main.TaskView> tasksBeforeOrOnJan12 = api.list(null, null, null, null, "2024-01-12", null, null);
        assertEquals(2, tasksBeforeOrOnJan12.size());

        List<Main.TaskView> tasksOnOrAfterJan12 = api.list(null, null, null, null, null, "2024-01-12", null);
        assertEquals(2, tasksOnOrAfterJan12.size());

        List<Main.TaskView> tasksBetweenJan11AndJan12 = api.list(null, null, null, null, "2024-01-12", "2024-01-11", null);
        assertEquals(2, tasksBetweenJan11AndJan12.size());

        List<Main.TaskView> tasksOnExactDate = api.list(null, null, null, null, "2024-01-12", "2024-01-12", null);
        assertEquals(1, tasksOnExactDate.size());

        List<Main.TaskView> tasksOnExactDateNoMatch = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(0, tasksOnExactDateNoMatch.size());
    }

    @Test
    void testSortTasksDefaultOrder() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 3, "2024-01-09", "Home");
        int id4 = api.create("Task D", 3, "2024-01-09", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task D", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
        assertEquals("Task B", tasks.get(3).title);
    }

    @Test
    void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|work" + 
            "\n2|Task B|5||false|home";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-10", "Work");
        });

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });

        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });

        Exception exception6 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999999999, "Task A", 3, "2024-01-10", "Work");
        });

        Exception exception7 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999999999, "Task A", 0, "2024-01-10", "Work");
        });

        Exception exception8 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999999999, "Task A", 6, "2024-01-10", "Work");
        });

        Exception exception9 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999999999, "Task A", 3, "invalid-date", "Work");
        });

        Exception exception10 = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999999999, true);
        });

        assertEquals("Title cannot be null or blank", exception1.getMessage());
        assertEquals("Title cannot be null or blank", exception2.getMessage());
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());
        assertEquals("Priority must be between 1 and 5", exception4.getMessage());
        assertEquals("Invalid date format", exception5.getMessage());
        assertEquals("Task not found", exception6.getMessage());
        assertEquals("Priority must be between 1 and 5", exception7.getMessage());
        assertEquals("Priority must be between 1 and 5", exception8.getMessage());
        assertEquals("Invalid date format", exception9.getMessage());
        assertEquals("Task not found", exception10.getMessage());
    }
}