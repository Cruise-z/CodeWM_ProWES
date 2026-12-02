import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that the main method returns normally without throwing any exceptions.
        Main.main(new String[]{});
        // Since main does nothing, we simply call it and expect it to complete without error.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a single task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick: task should move to RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Second tick: task should progress to 25%.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // Third tick: task should progress to 50%.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // Fourth tick: task should progress to 75%.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // Fifth tick: task should be completed.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that a cancelled task freezes its progress and that output names are safely normalized and handle collisions.
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue first task.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Enqueue second task with the same desired name.
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the first task to RUNNING at 0% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance the first task to 25% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should not advance while the first is canceled.
        downloader.tick();
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // The second task should move to RUNNING at 0% progress on the next tick.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Advance the second task to 25% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // Advance the second task to 50% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        // Advance the second task to 75% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        // Advance the second task to 100% progress, marking it as COMPLETED.
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that URLs are correctly validated.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://")); // Invalid, host is empty.
        assertFalse(Main.isValidUrl(""));       // Invalid, empty string.
        assertFalse(Main.isValidUrl("invalid"));  // Invalid, no scheme.
        assertFalse(Main.isValidUrl("http:"));    // Invalid, host is missing.
        assertFalse(Main.isValidUrl("http:/"));   // Invalid, host is missing.
        assertFalse(Main.isValidUrl("http:///")); // Invalid, host is missing.
        assertFalse(Main.isValidUrl("http:example.com")); // Invalid, missing //.
        assertFalse(Main.isValidUrl("http:/example.com"));  // Invalid, missing /.
        assertFalse(Main.isValidUrl("http://.com"));        // Invalid, host is a single dot.
        assertFalse(Main.isValidUrl("http://.."));          // Invalid, host is two dots.
        assertFalse(Main.isValidUrl("http://example..com"));  // Invalid, host contains double dot.
        assertFalse(Main.isValidUrl("http://example.com:"));  // Valid, port can be optional.
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));  // Valid, path is allowed.
        assertTrue(Main.isValidUrl("https://example.com/path?query=param&key=value#fragment"));  // Valid, query and fragment are allowed.
    }
}