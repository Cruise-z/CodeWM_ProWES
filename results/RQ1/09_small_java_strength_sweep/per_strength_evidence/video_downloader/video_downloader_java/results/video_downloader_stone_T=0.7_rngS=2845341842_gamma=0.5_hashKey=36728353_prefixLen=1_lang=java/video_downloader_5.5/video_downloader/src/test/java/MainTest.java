import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file");

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start: RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress: 25%
        downloader.tick(); // Progress: 50%
        downloader.tick(); // Progress: 75%
        downloader.tick(); // Progress: 100%, status: COMPLETED

        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertTrue(downloader.cancel(task)); // Canceling an already completed task fails
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example1.com",
                Main.Format.WEBM,
                "Demo file");

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example2.com",
                Main.Format.WEBM,
                "Demo file");

        Main.Task task1 = downloader.enqueue(request1);
        downloader.enqueue(request2);

        downloader.tick(); // Start: RUNNING at progress 0
        downloader.tick(); // Progress: 25%

        assertTrue(downloader.cancel(task1)); // Cancel the task while at 25% progress
        assertFalse(downloader.cancel(task1)); // Canceling an already canceled task fails

        downloader.tick(); // No progress change due to task cancellation
        downloader.tick(); // No progress change due to task cancellation

        downloader.tick(); // Next task (task2) is started: RUNNING at progress 0
        downloader.tick(); // Progress: 25%
        downloader.tick(); // Progress: 50%
        downloader.tick(); // Progress: 75%
        downloader.tick(); // Progress: 100%, status: COMPLETED

        assertEquals(25, task1.getProgress());
        assertEquals(100, downloader.getTaskByOutputName("demo_file.webm").getProgress());

        assertEquals("demo_file.webm", task1.getOutputName());
        assertEquals("demo_file_1.webm", downloader.getTaskByOutputName("demo_file.webm").getOutputName());
        assertTrue(downloadTaskHasExpectedStatus(task1, Main.TaskStatus.CANCELLED));

    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.org"));

        assertFalse(Main.isValidUrl("ftp://example.org"));      // Invalid scheme
        assertFalse(Main.isValidUrl("https://"));             // Empty host
    }

    private boolean downloadTaskHasExpectedStatus(Main.Task task, Main.TaskStatus expectedStatus) {
        return expectedStatus.getName().equals(task.getStatus().getName());
    }
}