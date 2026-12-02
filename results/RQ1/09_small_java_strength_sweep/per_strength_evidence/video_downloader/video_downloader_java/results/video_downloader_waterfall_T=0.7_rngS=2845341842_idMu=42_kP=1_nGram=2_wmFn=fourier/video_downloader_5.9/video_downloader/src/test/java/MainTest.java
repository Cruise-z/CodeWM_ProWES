import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main returns without throwing exceptions
        Main.main(new String[]{});
        // No assertion needed as the absence of an exception proves the method returns normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a single task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // Initial state should be PENDING
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick should start the task as RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick should increase progress to 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // Third tick should increase progress to 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // Fourth tick should increase progress to 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // Fifth tick should increase progress to 100 and mark the task as COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes the task progress and handles naming collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Initial state should be PENDING for both tasks
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task1.getProgress());
        assertEquals(0, task2.getProgress());

        // First tick should start task1 as RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick should increase task1 progress to 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel task1, which should freeze its progress and mark it as CANCELED
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not change task1's progress or status
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Third tick should start task2 as RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Fourth tick should increase task2 progress to 25
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Fifth tick should increase task2 progress to 50
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Sixth tick should increase task2 progress to 75
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Seventh tick should increase task2 progress to 100 and mark it as COMPLETED
        downloader.tick();
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Safe naming should handle collisions and append _1 for the second identical name
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://"));     // Invalid as host is empty
    }
}