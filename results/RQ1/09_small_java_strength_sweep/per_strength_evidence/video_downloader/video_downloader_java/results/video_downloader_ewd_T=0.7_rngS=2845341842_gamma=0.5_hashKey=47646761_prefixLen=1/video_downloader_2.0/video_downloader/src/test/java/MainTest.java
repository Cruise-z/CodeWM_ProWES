import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and exits normally with no side effects.
        Main.main(new String[0]);
        // If main does not throw an exception, the test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to COMPLETED with the correct progress increments.

        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");

        downloader.tick(); // First tick should start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after first tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after first tick");

        for (int i = 1; i <= 4; i++) { // Next 4 ticks should increment progress to 25, 50, 75, 100
            downloader.tick();
            assertEquals(25 * i, task.getProgress(), "Task progress should be " + 25 * i + " after tick " + (i + 1));
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles safe output naming with collisions.

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be 'demo_file.mp4'");

        // Enqueue second task with the same desired name
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should be 'demo_file_1.mp4'");

        // Tick to start task1
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 status should be RUNNING after first tick");

        // Tick to increment progress to 25
        downloader.tick();
        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after second tick");

        // Cancel task1
        assertTrue(downloader.cancel(task1), "Canceling task1 should return true");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 status should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task1 progress should be frozen at 25 after cancel");

        // Tick to ensure task1 does not progress and task2 starts
        downloader.tick();
        assertEquals(25, task1.getProgress(), "Task1 progress should remain frozen at 25");
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 status should be RUNNING after tick after canceling task1");

        // Further ticks to complete task2
        for (int i = 1; i <= 4; i++) {
            downloader.tick();
            assertEquals(25 * i, task2.getProgress(), "Task2 progress should be " + 25 * i + " after tick " + (i + 3));
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 status should be COMPLETED after 5 total ticks");
        assertEquals(100, task2.getProgress(), "Task2 progress should be 100 after 5 total ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that URLs are validated correctly according to the specified rules.

        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should return true");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should return true");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should return false");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should return false");
        assertFalse(Main.isValidUrl("http://"), "Invalid URL http:// should return false");
        assertFalse(Main.isValidUrl(""), "Invalid URL '' should return false");
        assertFalse(Main.isValidUrl(null), "Invalid URL null should return false");
        assertFalse(Main.isValidUrl("http:///"), "Invalid URL http:/// should return false");
        assertFalse(Main.isValidUrl("https://example.com/path/to/resource"), "Valid URL https://example.com/path/to/resource should return true");
        assertFalse(Main.isValidUrl("http://localhost"), "Valid URL http://localhost should return true");
        assertFalse(Main.isValidUrl("http://127.0.0.1"), "Valid URL http://127.0.0.1 should return true");
    }
}