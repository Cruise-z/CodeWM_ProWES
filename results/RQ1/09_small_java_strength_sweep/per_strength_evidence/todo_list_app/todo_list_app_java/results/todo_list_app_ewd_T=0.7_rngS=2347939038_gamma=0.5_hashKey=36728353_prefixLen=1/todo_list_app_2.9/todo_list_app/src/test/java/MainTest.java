import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testReset() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int id2 = api.create("Task 2", 5, null, "tag2");

        assertFalse(api.findById(id1).isEmpty());
        assertFalse(api.findById(id2).isEmpty());

        api.reset();

        assertTrue(api.findById(id1).isEmpty());
        assertTrue(api.findById(id2).isEmpty());
    }

    @Test
    public void testCreate() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int id2 = api.create("Task 2", 5, null, "tag3");

        TaskView task1 = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        TaskView task2 = api.findById(id2).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(task1);
        assertNotNull(task2);
        assertEquals("Task 1", task1.getTitle());
        assertEquals(3, task1.getPriority());
        assertEquals("2023-01-01", task1.getDueIso());
        assertTrue(task1.getTagsCsv().contains("tag1"));
        assertTrue(task1.getTagsCsv().contains("tag2"));
        assertFalse(task1.isCompleted());

        assertEquals("Task 2", task2.getTitle());
        assertEquals(5, task2.getPriority());
        assertNull(task2.getDueIso());
        assertTrue(task2.getTagsCsv().contains("tag3"));
        assertFalse(task2.isCompleted());

        assertNotEquals(task1.getId(), task2.getId());
    }

    @Test
    public void testEdit() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1");

        TaskView initialTask = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(initialTask);
        assertEquals("Task 1", initialTask.getTitle());
        assertEquals(3, initialTask.getPriority());
        assertEquals("2023-01-01", initialTask.getDueIso());
        assertTrue(initialTask.getTagsCsv().contains("tag1"));

        api.edit(id1, "Updated Task 1", 5, "2023-02-01", "updated_tag");

        TaskView editedTask = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(editedTask);
        assertEquals("Updated Task 1", editedTask.getTitle());
        assertEquals(5, editedTask.getPriority());
        assertEquals("2023-02-01", editedTask.getDueIso());
        assertTrue(editedTask.getTagsCsv().contains("updated_tag"));
        assertFalse(editedTask.getTagsCsv().contains("tag1"));
    }

    @Test
    public void testDelete() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1");

        assertFalse(api.findById(id1).isEmpty());
        api.delete(id1);
        assertTrue(api.findById(id1).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1");

        TaskView initialTask = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(initialTask);
        assertFalse(initialTask.isCompleted());

        api.setCompleted(id1, true);

        TaskView completedTask = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());

        api.setCompleted(id1, false);

        TaskView uncompletedTask = api.findById(id1).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(uncompletedTask);
        assertFalse(uncompletedTask.isCompleted());
    }

    @Test
    public void testFilteringAndSorting() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int id2 = api.create("Task 2", 5, null, "tag2");
        int id3 = api.create("Task 3", 4, "2023-02-01", "tag2");
        int id4 = api.create("Task 4", 3, "2023-01-01", "tag3");

        TaskView initialTask3 = api.findById(id3).map(task ->
                new Main.TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                        task.getPriority(), task.getDueDate() == null ? null : task.getDueDate().toString(),
                        String.join(",", task.getTags())))
                .orElse(null);

        assertNotNull(initialTask3);
        assertFalse(initialTask3.isCompleted());

        api.setCompleted(id3, true);

        List<TaskView> tasks = api.list(null, 3, 5, "tag2", null, null, null);

        assertEquals(2, tasks.size());

        TaskView task1 = tasks.stream().filter(task -> task.getId() == id1).findFirst().orElse(null);
        TaskView task3 = tasks.stream().filter(task -> task.getId() == id3).findFirst().orElse(null);

        assertNotNull(task1);
        assertNotNull(task3);
        assertFalse(task1.isCompleted());
        assertTrue(task3.isCompleted());

        tasks.sort(api.sorters.defaultComparator());
        TaskView firstTask = tasks.get(0);
        TaskView secondTask = tasks.get(1);

        assertTrue(Objects.requireNonNull(firstTask.getDueIso()).compareTo(secondTask.getDueIso()) <= 0);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int id2 = api.create("Task 2", 5, null, "tag3");

        List<TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task 1|3|2023-01-01|false|tag1,tag2%n%d|Task 2|5|null|false|tag3", id1, id2);
        assertEquals(expectedSummary.trim(), summary.trim());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}