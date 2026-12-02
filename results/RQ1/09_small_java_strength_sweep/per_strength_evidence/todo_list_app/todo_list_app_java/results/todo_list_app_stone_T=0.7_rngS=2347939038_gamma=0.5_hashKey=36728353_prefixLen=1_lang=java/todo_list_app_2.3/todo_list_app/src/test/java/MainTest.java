import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id, "Updated Task A", 4, "2024-01-11", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> 
            task.id == id &&
            task.title.equals("Updated Task A") &&
            task.priority == 4 &&
            task.dueIso.equals("2024-01-11") &&
            task.tagsCsv.equals("important,personal")
        ));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(task -> 
            task.id == id &&
            task.completed
        ));
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id1, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(id2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(id2, highPriorityTasks.get(0).id);

        List<Main.TaskView> midPriorityTasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals(id1, midPriorityTasks.get(0).id);
    }

    @Test
    public void testFilterByDueDateBounds() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-12", "Home");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-12", "2024-01-12", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals(id2, tasksBetweenDates.get(0).id);

        List<Main.TaskView> tasksOnOrBeforeDate = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(1, tasksOnOrBeforeDate.size());
        assertEquals(id1, tasksOnOrBeforeDate.get(0).id);

        List<Main.TaskView> tasksOnOrAfterDate = api.list(null, null, null, null, null, "2024-01-11", null);
        assertEquals(2, tasksOnOrAfterDate.size());
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task C", 3, "2024-01-15", "Personal");
        api.create("Task A", 5, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-10", "Home");
        api.create("Task D", 3, null, "Other");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            String.format("%d|Task A|3|2024-01-10|false|work", id1),
            String.format("%d|Task B|5|null|true|home", id2)
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> 
            api.create("", 3, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 0, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 6, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.create("Task A", 3, "2024-02-30", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(1, "", 3, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(1, "Task A", 0, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(1, "Task A", 6, "2024-01-10", "Work")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.edit(1, "Task A", 3, "2024-02-30", "Work")
        );
    }

    @Test
    public void testCustomSort() {
        api.create("Task C", 3, "2024-01-15", "Personal");
        api.create("Task A", 5, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-10", "Home");
        api.create("Task D", 3, null, "Other");

        List<Main.TaskView> tasksByTitleAsc = api.list(null, null, null, null, null, null, "title,asc");
        assertEquals("Task A", tasksByTitleAsc.get(0).title);
        assertEquals("Task B", tasksByTitleAsc.get(1).title);
        assertEquals("Task C", tasksByTitleAsc.get(2).title);
        assertEquals("Task D", tasksByTitleAsc.get(3).title);

        List<Main.TaskView> tasksByTitleDesc = api.list(null, null, null, null, null, null, "title,desc");
        assertEquals("Task D", tasksByTitleDesc.get(0).title);
        assertEquals("Task C", tasksByTitleDesc.get(1).title);
        assertEquals("Task B", tasksByTitleDesc.get(2).title);
        assertEquals("Task A", tasksByTitleDesc.get(3).title);

        List<Main.TaskView> tasksByPriorityAsc = api.list(null, null, null, null, null, null, "priority,asc");
        assertEquals("Task C", tasksByPriorityAsc.get(0).title);
        assertEquals("Task A", tasksByPriorityAsc.get(1).title);
        assertEquals("Task B", tasksByPriorityAsc.get(2).title);
        assertEquals("Task D", tasksByPriorityAsc.get(3).title);

        List<Main.TaskView> tasksByPriorityDesc = api.list(null, null, null, null, null, null, "priority,desc");
        assertEquals("Task A", tasksByPriorityDesc.get(0).title);
        assertEquals("Task B", tasksByPriorityDesc.get(1).title);
        assertEquals("Task C", tasksByPriorityDesc.get(2).title);
        assertEquals("Task D", tasksByPriorityDesc.get(3).title);

        List<Main.TaskView> tasksByIdAsc = api.list(null, null, null, null, null, null, "id,asc");
        assertEquals("Task A", tasksByIdAsc.get(0).title);
        assertEquals("Task B", tasksByIdAsc.get(1).title);
        assertEquals("Task C", tasksByIdAsc.get(2).title);
        assertEquals("Task D", tasksByIdAsc.get(3).title);

        List<Main.TaskView> tasksByIdDesc = api.list(null, null, null, null, null, null, "id,desc");
        assertEquals("Task D", tasksByIdDesc.get(0).title);
        assertEquals("Task C", tasksByIdDesc.get(1).title);
        assertEquals("Task B", tasksByIdDesc.get(2).title);
        assertEquals("Task A", tasksByIdDesc.get(3).title);

        assertThrows(IllegalArgumentException.class, () -> 
            api.list(null, null, null, null, null, null, "invalidField,asc")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.list(null, null, null, null, null, null, "title,ascending")
        );

        assertThrows(IllegalArgumentException.class, () -> 
            api.list(null, null, null, null, null, null, "priority,desc,asc")
        );
    }
}