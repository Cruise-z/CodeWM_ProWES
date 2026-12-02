import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateAndRetrieveTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work", "urgent");
        assertEquals(1, taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Sample Task", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-10-01", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-11-01", "initialTag");
        api.edit(taskId, "Updated Title", 5, "2023-12-01", "updatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-12-01", tasks.get(0).dueIso);
        assertEquals("initialtag,updatedtag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("TaskToDelete", 4, "2023-09-01", "deletion");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2023-09-01", "completeTag");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 1, "2023-09-01", "tag1");
        int taskId2 = api.create("Task 2", 2, "2023-09-02", "tag2");
        api.setCompleted(taskId2, true);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("TaskWithTag1", 1, "2023-09-01", "tag1", "common");
        api.create("TaskWithTag2", 2, "2023-09-02", "tag2", "common");
        List<Main.TaskView> tasksWithTag = api.list(null, null, null, "common", null, null, null);
        assertEquals(2, tasksWithTag.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2023-09-01", "low");
        api.create("High Priority", 5, "2023-09-02", "high");
        List<Main.TaskView> tasksInMiddleRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(0, tasksInMiddleRange.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("TaskBefore", 1, "2023-09-01", "before");
        api.create("TaskOnBound", 2, "2023-09-02", "onbound");
        api.create("TaskAfter", 3, "2023-09-03", "after");
        List<Main.TaskView> tasksInRange = api.list(null, null, null, null, "2023-09-02", "2023-09-02", null);
        assertEquals(1, tasksInRange.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 3, "2023-09-03", "tag");
        api.create("Task A", 5, "2023-09-01", "tag");
        api.create("Task B", 5, "2023-09-01", "tag");
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task A", sortedTasks.get(0).title);
        assertEquals("Task B", sortedTasks.get(1).title);
        assertEquals("Task C", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 1, "2023-09-01", "tag1", "tag2");
        api.create("Task 2", 2, null, "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|1|2023-09-01|false|tag1,tag2\n2|Task 2|2||false|tag2", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-09-01", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-09-01", "tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "tag"));
    }
}