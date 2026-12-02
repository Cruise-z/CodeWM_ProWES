import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the runtime
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        Main.TaskView taskA = findTaskById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertTrue(taskA.getTagsCsv().contains("work"));
        assertTrue(taskA.getTagsCsv().contains("urgent"));

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(taskB.getTagsCsv().contains("home"));
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "OldTag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "NewTag");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = findTaskById(tasks, id);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals("2024-02-20", updatedTask.getDueIso());
        assertTrue(updatedTask.getTagsCsv().contains("newtag"));
        assertFalse(updatedTask.getTagsCsv().contains("oldtag"));
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Deletable Task", 1, "2024-03-10");

        // Delete the task
        api.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskById(tasks, id));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Complete Me", 2, "2024-04-15");

        // Mark as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView completedTask = findTaskById(tasks, id);
        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());

        // Mark as incomplete
        api.setCompleted(id, false);

        // List tasks to verify incompletion
        tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView incompleteTask = findTaskById(tasks, id);
        assertNotNull(incompleteTask);
        assertFalse(incompleteTask.isCompleted());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task C", 3, "2024-05-10", "School");
        api.create("Task D", 4, null, "School", "Study");

        // List tasks by tag
        List<Main.TaskView> schoolTasks = api.list(null, null, null, "school", null, null, null);
        assertEquals(2, schoolTasks.size());

        List<Main.TaskView> studyTasks = api.list(null, null, null, "study", null, null, null);
        assertEquals(1, studyTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, "2024-06-10");
        api.create("Medium Priority", 3, "2024-06-20");
        api.create("High Priority", 5, "2024-06-30");

        // List tasks by priority range
        List<Main.TaskView> lowToMediumTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMediumTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Due Jan 1st", 2, "2024-01-01");
        api.create("Due Jan 2nd", 2, "2024-01-02");
        api.create("Due Jan 3rd", 2, "2024-01-03");

        // List tasks by due date bounds
        List<Main.TaskView> middleTask = api.list(null, null, null, null, "2024-01-02", "2024-01-02", null);
        assertEquals(1, middleTask.size());

        List<Main.TaskView> firstAndSecondTask = api.list(null, null, null, null, "2024-01-02", "2024-01-01", null);
        assertEquals(2, firstAndSecondTask.size());

        List<Main.TaskView> secondAndThirdTask = api.list(null, null, null, null, "2024-01-03", "2024-01-02", null);
        assertEquals(2, secondAndThirdTask.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Z Last", 2, "2024-12-31");
        api.create("Y Middle", 2, "2024-12-30");
        api.create("X First", 2, "2024-12-29");
        api.create("W No Due Date", 2, null);
        api.create("V Another No Due Date", 2, null);
        api.create("U Highest Priority", 5, "2024-12-31");
        api.create("T Lowest Priority", 1, "2024-12-31");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("W No Due Date", tasks.get(0).getTitle());
        assertEquals("V Another No Due Date", tasks.get(1).getTitle());
        assertEquals("T Lowest Priority", tasks.get(2).getTitle());
        assertEquals("Z Last", tasks.get(6).getTitle());

        // List tasks to verify sorting by title
        List<Main.TaskView> sortByTitle = api.list(null, null, null, null, null, null, "title");
        assertEquals("T Lowest Priority", sortByTitle.get(0).getTitle());
        assertEquals("U Highest Priority", sortByTitle.get(5).getTitle());
        assertEquals("W No Due Date", sortByTitle.get(6).getTitle());

        // List tasks to verify sorting by priority
        List<Main.TaskView> sortByPriority = api.list(null, null, null, null, null, null, "priority");
        assertEquals("U Highest Priority", sortByPriority.get(0).getTitle());
        assertEquals("T Lowest Priority", sortByPriority.get(6).getTitle());

        // List tasks to verify sorting by id
        List<Main.TaskView> sortById = api.list(null, null, null, null, null, null, "id");
        assertEquals("Z Last", sortById.get(6).getTitle());
    }

    @Test
    void testSummarize() {
        // Create tasks
        int id1 = api.create("Summary Task 1", 2, "2024-09-01", "Tag1");
        int id2 = api.create("Summary Task 2", 4, "2024-09-02", "Tag2", "Tag3");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            id1 + "|Summary Task 1|2|2024-09-01|false|tag1\n" +
            id2 + "|Summary Task 2|4|2024-09-02|false|tag2,tag3";

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-09-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-09-01");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Validate date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 2, "invalid-date");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd)", dateException.getMessage());

        // Validate tag normalization
        int id = api.create("Valid Title", 2, "2024-09-01", "  NormalizedTag ", "  Duplicate   ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(tasks, id);
        assertNotNull(task);
        assertTrue(task.getTagsCsv().contains("normalizedtag"));
        assertFalse(task.getTagsCsv().contains("duplicate"));

        // Ensure id immutability during edit
        id = api.create("Original Title", 2, "2024-09-01");
        api.edit(id, "New Title", null, null);
        List<Main.TaskView> editedTasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView editedTask = findTaskById(editedTasks, id);
        assertNotNull(editedTask);
        assertEquals(id, editedTask.getId());
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}