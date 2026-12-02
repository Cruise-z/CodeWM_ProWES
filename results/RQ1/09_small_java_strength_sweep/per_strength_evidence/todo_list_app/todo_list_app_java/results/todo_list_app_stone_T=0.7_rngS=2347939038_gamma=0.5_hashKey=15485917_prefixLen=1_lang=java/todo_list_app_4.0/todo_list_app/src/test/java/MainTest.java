import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        this.api = main.new API();
        this.api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create two tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are correct and unique
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate list size
        assertEquals(2, tasks.size());

        // Validate task details
        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);
        
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,work,urgent", taskA.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);

        // Edit task A
        api.edit(taskA.id, "Updated Task A", 4, "2024-02-01", "Updated Work", "Updated Urgent");

        List<Main.TaskView> editedTasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTaskA = editedTasks.stream()
                                              .filter(task -> task.id == taskA.id)
                                              .findFirst()
                                              .orElseThrow(AssertionError::new);
        
        assertEquals(1, updatedTaskA.id);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertFalse(updatedTaskA.completed);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-01", updatedTaskA.dueIso);
        assertEquals("updated home,updated urgent,updated work", updatedTaskA.tagsCsv);

        // Delete task A
        api.delete(updatedTaskA.id);
        
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);

        assertFalse(remainingTasks.stream()
                                    .anyMatch(task -> task.id == taskA.id));
    }

    @Test
    public void testTaskCompletion() {
        int id = api.create("Task C", 3, "2023-05-05", "Personal");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        Main.TaskView initialTask = tasks.get(0);
        
        assertFalse(initialTask.completed);

        api.setCompleted(initialTask.id, true);

        List<Main.TaskView> tasksAfterCompletion = api.list(true, null, null, null, null, null, null);

        Main.TaskView completedTask = tasksAfterCompletion.get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testTaskListingWithFiltersAndSorting() {
        api.create("Task 1", 3, "2023-05-05", "Work", "Urgent");
        api.create("Task 2", 4, "2023-05-06", "Personal", "Normal");
        api.create("Task 3", 3, "2023-05-06", "Work", "Normal");
        api.create("Task 4", 3, null, "Home");

        List<Main.TaskView> filteredTasks = api.list(
            false,  // completed
            3,      // min priority
            4,      // max priority
            "Work", // tag
            "2023-05-06", // due before
            "2023-05-05", // due after
            null      // no sortSpec, use default
        );

        assertFalse(filteredTasks.stream()
                                .anyMatch(t -> t.id == 4));  // Task 4 has no due date
        assertFalse(filteredTasks.stream()
                                .anyMatch(t -> t.priority == 3 && t.tagsCsv.equals("home")));  // Task 4 has different tag

        Main.TaskView firstFilteredTask = filteredTasks.get(0);

        assertEquals(1, firstFilteredTask.id);
        assertEquals("Task 1", firstFilteredTask.title);
        assertFalse(firstFilteredTask.completed);
        assertEquals(3, firstFilteredTask.priority);
        assertEquals("2023-05-05", firstFilteredTask.dueIso);
        assertEquals("normal,work,urgent", firstFilteredTask.tagsCsv);

        Main.TaskView secondFilteredTask = filteredTasks.get(1);

        assertEquals(3, secondFilteredTask.id);
        assertEquals("Task 3", secondFilteredTask.title);
        assertFalse(secondFilteredTask.completed);
        assertEquals(3, secondFilteredTask.priority);
        assertEquals("2023-05-06", secondFilteredTask.dueIso);
        assertEquals("normal,work", secondFilteredTask.tagsCsv);
    }

    @Test
    public void testTaskSummaryStability() {
        api.create("Task A", 3, "2023-05-05", "Work", "Urgent");
        api.create("Task B", 4, "2023-05-06", "Personal", "Normal");
        api.create("Task C", 3, "2023-05-06", "Work", "Normal");
        api.create("Task D", 3, null, "Home");  // No due date
        api.create("Task E", 3, "2023-05-05", "");  // No tags

        List<Main.TaskView> tasks = api.list(
            false,  // completed
            null,   // min priority
            null,   // max priority
            null,   // no tags
            null,   // no due date before
            null,   // no due date after
            null    // no sortSpec, use default
        );

        String summary = api.summarize(tasks);
        
        String expectedSummary = String.join(
            "\n",
            "1|Task A|3|2023-05-05|false|normal,work,urgent",
            "2|Task B|4|2023-05-06|false|normal,personal",
            "3|Task C|3|2023-05-06|false|normal,work",
            "4|Task D|3|null|false|home",
            "5|Task E|3|2023-05-05|false|"
        );
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        Exception e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("", 3, "2023-05-05", "Work")
        );
        
        assertTrue(e.getMessage().contains("Title cannot be null or blank"));
    
        e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("Task X", 6, "2023-05-05", "Work")
        );
        
        assertTrue(e.getMessage().contains("Priority must be between 1 and 5"));
    
        e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("Task X", 3, "INVALID_DATE", "Work")
        );
        
        assertTrue(e.getMessage().contains("Date format must be yyyy-MM-dd"));

        e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("Task X", 3, "", "Work")
        );
        
        assertFalse(e.getMessage().contains("Date format must be yyyy-MM-dd"));

        e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.create("Task X", 3, "2023-05-05", null)
        );
        
        assertFalse(e.getMessage().contains("Date format must be yyyy-MM-dd"));

        e = assertThrows(
            IllegalArgumentException.class, 
            () -> api.edit(1, "", 3, "2023-05-05", "Work")
        );
        
        assertTrue(e.getMessage().contains("Task with id 1 not found"));
    }
}