import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCreateValidTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("home,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.edit(taskId, "Buy groceries online", 4, "2023-12-30", "online shopping");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries online", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-30", taskView.dueIso);
        assertEquals("online shopping", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        int taskId2 = api.create("Walk dog", 1, "2023-12-30", "pet");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(1, completeTasks.size());
        assertEquals("Buy groceries", incompleteTasks.get(0).title);
        assertEquals("Walk dog", completeTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        int taskId2 = api.create("Walk dog", 1, "2023-12-30", "pet");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);

        assertEquals(1, shoppingTasks.size());
        assertEquals("Buy groceries", shoppingTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Walk dog", 1, "2023-12-30", "pet");
        api.create("Finish project", 5, "2023-12-31", "work");

        List<Main.TaskView> mediumHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);

        assertEquals(2, mediumHighPriorityTasks.size());
        assertEquals("Buy groceries", mediumHighPriorityTasks.get(0).title);
        assertEquals("Finish project", mediumHighPriorityTasks.get(1).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Walk dog", 1, "2023-12-30", "pet");
        api.create("Finish project", 5, "2023-12-31", "work");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-31", "2023-12-30", null);

        assertEquals(3, tasksBetweenDates.size());
        assertEquals("Walk dog", tasksBetweenDates.get(0).title);
        assertEquals("Buy groceries", tasksBetweenDates.get(1).title);
        assertEquals("Finish project", tasksBetweenDates.get(2).title);
    }

    @Test
    public void testSortDefaultOrder() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Walk dog", 1, "2023-12-30", "pet");
        api.create("Finish project", 5, null, "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Walk dog", tasks.get(0).title); // due date 2023-12-30
        assertEquals("Buy groceries", tasks.get(1).title); // due date 2023-12-31
        assertEquals("Finish project", tasks.get(2).title); // no due date
    }

    @Test
    public void testSummarize() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Walk dog", 1, "2023-12-30", "pet");
        api.create("Finish project", 5, null, "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("2|Walk dog|1|2023-12-30|false|pet\n1|Buy groceries|3|2023-12-31|false|home,shopping\n3|Finish project|5|null|false|work", summary);
    }
}