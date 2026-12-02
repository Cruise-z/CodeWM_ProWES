import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() runs without throwing exceptions and exits normally.
        Main.main(new String[]{});
        // No assertion needed as the method should return normally with no IO or persistent state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a single task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // Initial state should be PENDING and progress should be 0.
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick should start the task.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick should increase progress to 25.
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Third tick should increase progress to 50.
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Fourth tick should increase progress to 75.
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Fifth tick should complete the task.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes the task progress and handles safe output naming collisions.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Initial state of task1 should be PENDING.
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Initial state of task2 should also be PENDING.
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Normalize output names for both tasks.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // First tick should start task1.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick should increase progress to 25.
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel task1 after reaching 25% progress.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not change task1's progress or status.
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Next task2 should start on next tick.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Fourth tick should increase task2's progress to 25.
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Fifth tick should increase task2's progress to 50.
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Sixth tick should increase task2's progress to 75.
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Seventh tick should complete task2.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Host is empty.
    }
}