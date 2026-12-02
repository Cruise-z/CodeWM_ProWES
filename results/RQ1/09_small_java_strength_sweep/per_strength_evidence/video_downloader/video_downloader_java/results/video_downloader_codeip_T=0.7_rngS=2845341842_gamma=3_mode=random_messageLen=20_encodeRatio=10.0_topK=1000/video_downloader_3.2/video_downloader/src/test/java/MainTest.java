
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns normally without throwing
        Main.main(new String[]{});
        // Since the main method is defined to not perform any IO, we check for normal exit without exceptions.
        // This is a very basic test to ensure the entry point does not crash.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Transition to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that task cancellation freezes the progress
        // and handles output name collision correctly

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Enqueue second task with the same desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://anotherexample.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the queue by one tick, making task1 RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance the queue by one more tick, making task1 progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // Verify that task1 remains CANCELLED and does not progress further
        downloader.tick(); // Try to advance the queue
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify that task2 starts RUNNING after task1 is canceled
        downloader.tick(); // Transition to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation logic
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));

        // Additional checks
        assertTrue(Main.isValidUrl("http://subdomain.example.co.uk/path/to/resource"));
        assertTrue(Main.isValidUrl("https://localhost:8080"));
        assertTrue(Main.isValidUrl("http://192.168.0.1/file.mp4"));
        assertFalse(Main.isValidUrl("http:///invalid-url"));
    }
}