import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main returns without throwing exceptions
        Main.main(new String[]{});
        // No assertion needed as the absence of an exception proves normal return
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "example_file");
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

        // Fifth tick should complete the task
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles name collisions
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

        // Enqueueing with same desired name should produce different safe names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Progress should increase to 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Progress should remain frozen after cancellation
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Second task should start running
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Progress should increase to 25
        downloader.tick();
        assertEquals(25, task2.getProgress());

        // Progress should increase to 50
        downloader.tick();
        assertEquals(50, task2.getProgress());

        // Progress should increase to 75
        downloader.tick();
        assertEquals(75, task2.getProgress());

        // Progress should increase to 100, completing the task
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Invalid due to empty host
    }
}