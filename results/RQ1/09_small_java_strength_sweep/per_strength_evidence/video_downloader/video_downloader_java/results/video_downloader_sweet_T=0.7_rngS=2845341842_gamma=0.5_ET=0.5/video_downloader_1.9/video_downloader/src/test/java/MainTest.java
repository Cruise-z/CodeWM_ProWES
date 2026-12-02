import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns without throwing any exceptions.
        Main.main(new String[]{});
        // No exception thrown, test passes.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the deterministic tick lifecycle of a task.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, the task should be COMPLETED with progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and handles naming collisions.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names according to the rules.
        String safeName1 = "demo_file.mp4";
        String safeName2 = "demo_file_1.mp4";
        assertEquals(safeName1, task1.getOutputName());
        assertEquals(safeName2, task2.getOutputName());

        // After 2 ticks, the first task should be RUNNING with progress 25.
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen.

        // After 3 more ticks, the second task should be RUNNING with progress 0.
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 5 total ticks for the second task, it should be COMPLETED with progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://")); // Host is empty
        assertFalse(Main.isValidUrl("")); // Empty URL
        assertFalse(Main.isValidUrl(null)); // Null URL
    }
}