import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return without throwing any exceptions
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Transition to RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        } // Progress increments to 25%, 50%, 75%, 100%

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // Start first task as RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(25, task1.getProgress());

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); // Successfully cancel the task

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        } // No further progress on canceled task

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Start second task as RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        } // Progress increments to 25%, 50%, 75%, 100%

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe output naming with collision handling
        assertEquals("demo_file.mp4", task1.getOutputName().toLowerCase(Locale.ROOT));
        assertEquals("demo_file_1.mp4", task2.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}