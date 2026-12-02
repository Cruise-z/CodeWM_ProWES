
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Since the main method is expected to return normally without IO, we check for normal exit.
        assertTrue(true); // This line asserts nothing but confirms the main method completes normally.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "output.mp4"));
        
        // Initial check after enqueue
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance to RUNNING after one tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance progress
        downloader.tick(); // 25
        downloader.tick(); // 50
        downloader.tick(); // 75
        downloader.tick(); // 100
        
        // Check if the task is completed
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(new Main.DownloadRequest("https://example1.com", Main.Format.MP4, "Demo file 1.mp4"));
        Main.Task task2 = downloader.enqueue(new Main.DownloadRequest("https://example2.com", Main.Format.MP4, "Demo file 1.mp4"));
        
        // Initial checks
        assertEquals("demo_file_1.mp4", task1.getOutputName());
        assertEquals("demo_file_2.mp4", task2.getOutputName());

        // Advance to RUNNING after one tick
        downloader.tick();

        // Advance progress
        downloader.tick(); // 25
        downloader.tick(); // 50
        
        // Cancel first task and verify its status and progress
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Advance remaining task to COMPLETED
        downloader.tick(); // 75
        downloader.tick(); // 100
        
        // Check if the second task is completed and the progress is accurate
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // 25
        downloader.tick(); // 50
        downloader.tick(); // 75
        downloader.tick(); // 100
        
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify that task1 remains CANCELLED and does not progress further
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid https URL with path
        assertTrue(Main.isValidUrl("http://host"));         // Valid http URL without path
        assertFalse(Main.isValidUrl("ftp://example.com"));    // Invalid URL due to wrong schema
        assertFalse(Main.isValidUrl("https://"));             // Invalid URL due to empty host/path

        // Additional checks for edge cases
        assertTrue(Main.isValidUrl("https://subdomain.example.co.uk/some/path"));
        assertTrue(Main.isValidUrl("http://localhost"));
    }
}