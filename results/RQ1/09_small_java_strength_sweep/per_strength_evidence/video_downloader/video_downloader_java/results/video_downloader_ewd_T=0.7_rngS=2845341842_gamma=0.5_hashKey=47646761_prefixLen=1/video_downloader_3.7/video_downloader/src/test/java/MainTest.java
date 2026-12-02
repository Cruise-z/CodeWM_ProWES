
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Test the lifecycle from PENDING to RUNNING to COMPLETED with correct progress increments
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state.");

        downloader.tick();  // Start task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after first tick.");
        assertEquals(0, task.getProgress(), "Progress should be 0 after first tick.");

        for (int i = 0; i < 4; i++) {  // Advance progress to 100%
            downloader.tick();
        }

        assertEquals(100, task.getProgress(), "Progress should be 100 after five ticks.");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after five ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Test cancellation freezes progress and safe output name normalization and collision handling
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");

        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Normalized output name should be 'demo_file.mp4'.");
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus(), "Task1 should start in PENDING state.");

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Normalized output name should be 'demo_file_1.mp4'.");
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task2 should start in PENDING state.");

        downloader.tick();  // Start task1
        assertEquals(0, task1.getProgress(), "Progress should be 0 after first tick.");

        for (int i = 0; i < 1; i++) {  // Advance progress to 25%
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Progress should be 25 after two ticks.");
        assertEquals(true, downloader.cancel(task1), "Canceling Task1 should return true.");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation.");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancellation.");

        for (int i = 0; i < 5; i++) {  // Try advancing task1 and starting task2
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Progress should still be frozen at 25 after further ticks.");
        assertEquals(0, task2.getProgress(), "Task2 should start with progress 0 after task1 cancellation.");

        for (int i = 0; i < 5; i++) {  // Advance progress to 100%
            downloader.tick();
        }

        assertEquals(100, task2.getProgress(), "Progress should be 100 after five ticks.");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after five ticks.");
    }

    @Test
    public void testUrlValidationRules() {
        // Test URL validation accepts only http/https with nonempty host; path optional
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false.");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should return false.");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should return false.");
    }
}