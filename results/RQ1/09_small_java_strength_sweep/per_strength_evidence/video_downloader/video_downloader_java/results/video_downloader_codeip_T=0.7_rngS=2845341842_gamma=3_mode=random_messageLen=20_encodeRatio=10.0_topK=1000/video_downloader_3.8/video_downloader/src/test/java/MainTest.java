
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is intended not to do anything except returning normally,
        // we only need to invoke it and expect no exceptions to be thrown.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://host", Main.Format.MP4, "testFile");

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
        // This test checks the cancellation of a task and the safe naming collision handling
        Main.Downloader downloader = new Main.Downloader();
        
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://host", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://host", Main.Format.MP4, "Demo_File");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Transition to RUNNING at progress 0 for task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress 25 for task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should remain frozen

        downloader.tick(); // task1 is canceled, nothing changes for task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Transition to RUNNING at progress 0 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Progress 25 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Progress 50 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Progress 75 for task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Progress 100, status COMPLETED for task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify that task1 remained unchanged after being canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation logic
        assertTrue(Main.isValidUrl("https://example.com")); // Valid https URL
        assertTrue(Main.isValidUrl("http://host"));         // Valid http URL, minimum requirement
        assertFalse(Main.isValidUrl("ftp://example.com"));    // Invalid URL, not http or https
        assertFalse(Main.isValidUrl("https://"));             // Invalid URL, empty host
        assertTrue(Main.isValidUrl("http://host/path/file")); // Valid http URL, optional path
        assertTrue(Main.isValidUrl("https://host/path/"));    // Valid https URL, optional path
        assertTrue(Main.isValidUrl("http://localhost/"));    // Valid http URL, local host
        assertTrue(Main.isValidUrl("https://host/path?query=1")); // Valid https URL, query parameters
        assertTrue(Main.isValidUrl("http://host#fragment"));    // Valid http URL, fragment
    }
}