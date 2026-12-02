
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test checks that Main.main does not throw any exception and exits normally without side effects.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the single task should be RUNNING with 0 progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, progress should go to 25, 50, 75, 100; status should be COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue the first task with desired name "demo_file" and format MP4
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue the second task with desired name "demo_file" and format MP4
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Check that the normalized names are correct
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance task1 to progress 25
        downloader.tick(); // task1 becomes RUNNING
        downloader.tick(); // task1 progress becomes 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Progress of the canceled task should remain at 25
        downloader.tick(); // No effect on task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should remain PENDING after task1 is canceled
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Advance task2
        for (int i = 0; i < 5; i++) {
            downloader.tick(); // task2 transitions through PENDING to RUNNING to progress of 25, 50, 75, 100 and then COMPLETED
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("http://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com")); // Scheme is not 'http' or 'https'
        assertFalse(Main.isValidUrl("http://")); // Host is empty
        assertFalse(Main.isValidUrl("https:///path/to/resource")); // Scheme is valid but host is missing
        assertFalse(Main.isValidUrl("http:example.com")); // Scheme is valid but the host/path separator ':' is missing
    }
}