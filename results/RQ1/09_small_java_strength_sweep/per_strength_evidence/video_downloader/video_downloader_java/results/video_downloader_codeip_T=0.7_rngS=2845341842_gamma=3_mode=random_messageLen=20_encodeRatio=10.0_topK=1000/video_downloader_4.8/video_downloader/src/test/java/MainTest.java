// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns normally without throwing
        Main.main(new String[]{});
        // Since the main method is defined as doing nothing, we check that no exception is thrown.
        // This is implicit since the test framework will fail it with an exception.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance the downloader's state in ticks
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

        downloader.tick(); // Progress 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());

        // Check the final output filename naming
        assertEquals("test_video.mp4", task.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks safe name generation and the behavior of cancellation freezing progress
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://first-example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));

        // Enqueue second task with duplicate desired name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://second-example.com", Main.Format.MP4, "Demo_File");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));

        // Advance the downloader's state in ticks to make task1 RUNNING and reach 25% progress
        downloader.tick(); // Transition to RUNNING at progress 0 for task1
        downloader.tick(); // Progress 25 for task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));

        // Check if progress is frozen after canceling
        downloader.tick(); // task1 progress remains 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Ensure that task2 continues lifecycle independently after canceling task1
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

        downloader.tick(); // Progress 100, COMPLETED for task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check the final output filename naming
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testUrlValidationRules() {
        // This test checks URL validation logic as per API contract

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));  // Host-only valid HTTPs URL
        assertTrue(Main.isValidUrl("http://host"));        // Host-only valid HTTP URL

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));  // FTP scheme not accepted
        assertFalse(Main.isValidUrl("https://"));         // Host cannot be empty
        assertFalse(Main.isValidUrl("http://"));           // Host cannot be empty
        assertFalse(Main.isValidUrl("ftp://host/path"));    // FTP scheme not accepted
        assertFalse(Main.isValidUrl("http://host/path?query=1"));  // Path and query parameters should work but scheme not accepted
        assertFalse(Main.isValidUrl("http://host/path#fragment"));  // Path and fragment should work but scheme not accepted
    }
}