
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is intended to be a no-operation, we have nothing else to check here.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // Create a downloader and enqueue a valid download request
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "output_video");
        Main.Task task = downloader.enqueue(request);

        // Advance the downloader by ticks to check the progress lifecycle
        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // progress 100, status COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // Create a downloader and enqueue two valid download requests with the same desired filename
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "Demo file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "Demo file");
        Main.Task task2 = downloader.enqueue(request2);

        // Check the normalized output filenames for collisions
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the downloader by ticks to check the progress lifecycle and cancel task1
        downloader.tick(); // task1 starts RUNNING at progress 0
        downloader.tick(); // task1 progress 25
        assertTrue(downloader.cancel(task1)); // task1 is canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should remain frozen

        // Check the lifecycle of task2 after canceling task1
        downloader.tick(); // task2 is scheduled as the next pending task and should start RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // task2 progresses to 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task2 progresses to 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task2 progresses to 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task2 progresses to 100 and completes
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // task1's progress remains frozen after being cancelled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); 
    }

    @Test
    void testUrlValidationRules() {
        // Check various URL validation cases
        assertTrue(Main.isValidUrl("https://example.com"));  // Valid https URL
        assertTrue(Main.isValidUrl("http://host"));         // Valid http URL, minimal host only

        // Check invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));  // Invalid URL, ftp protocol
        assertFalse(Main.isValidUrl("https://"));         // Invalid URL, no host provided

        // Check valid but unusual URLs
        assertTrue(Main.isValidUrl("http://localhost/path/to/video?query=1"));  // Path and query included
        assertTrue(Main.isValidUrl("https://subdomain.example.co.uk/video.ext?query=1&param=2#fragment"));  // Complex host and query fragment

        // Check invalid URLs with malformed schemes
        assertFalse(Main.isValidUrl("htt://invalid"));  // Incorrect scheme
        assertFalse(Main.isValidUrl("/path/to/video"));  // Missing scheme
        assertFalse(Main.isValidUrl(":://missing-host/video.ext"));  // Missing host and invalid host separator
        assertFalse(Main.isValidUrl(":://example.com"));  // Missing scheme
    }
}