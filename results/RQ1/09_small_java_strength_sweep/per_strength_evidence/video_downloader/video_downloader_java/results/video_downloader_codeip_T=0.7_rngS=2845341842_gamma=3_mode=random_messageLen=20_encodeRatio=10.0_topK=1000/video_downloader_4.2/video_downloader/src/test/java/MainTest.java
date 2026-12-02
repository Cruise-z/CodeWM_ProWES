
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is expected to return normally with no IO, we do not expect any assertion other than successful execution
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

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

        downloader.tick(); // Progress 100 and status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());

        // Check output filename normalization
        assertEquals("test_video.mp4", task.getOutputName());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that task cancellation freezes the progress and safely handles output filename collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example1.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example2.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Transition first task to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel first task

        // Check if the progress is frozen after cancel
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // This tick should start the second task as the first one is canceled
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

        downloader.tick(); // Progress 100 and status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check if the second task is properly marked as completed
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the validity of URLs based on the rules defined in isValidUrl
        assertTrue(Main.isValidUrl("https://example.com"));  // Valid http and https URLs with non-empty host
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("http://localhost/path"));
        assertTrue(Main.isValidUrl("http://user:password@host/path"));

        assertFalse(Main.isValidUrl("ftp://example.com"));  // Invalid URL due to unsupported scheme
        assertFalse(Main.isValidUrl("https://"));  // Host cannot be empty
        assertFalse(Main.isValidUrl("http://localhost?query=1"));  // Path cannot have query parameters
        assertFalse(Main.isValidUrl("http://localhost#fragment"));  // Path cannot have hash fragments
        assertFalse(Main.isValidUrl("http://localhost/path/;"));  // Path cannot have semicolons
        assertFalse(Main.isValidUrl("http://localhost/path/,"));  // Path cannot have commas
        assertFalse(Main.isValidUrl("http://localhost/path/*"));  // Path cannot have asterisks
        assertFalse(Main.isValidUrl("http://localhost/path/+"));  // Path cannot have pluses
        assertFalse(Main.isValidUrl("http://localhost/path/$"));  // Path cannot have dollars

        // Additional cases to check the validity of URLs
        assertTrue(Main.isValidUrl("https://subdomain.example.co.uk/path"));
        assertTrue(Main.isValidUrl("http://user:password@subdomain.example.co.uk/path"));
    }
}