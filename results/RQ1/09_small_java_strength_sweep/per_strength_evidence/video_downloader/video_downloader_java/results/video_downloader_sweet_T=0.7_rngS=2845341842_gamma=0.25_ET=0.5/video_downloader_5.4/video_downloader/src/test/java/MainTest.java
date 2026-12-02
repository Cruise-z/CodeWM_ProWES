
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the proper progress lifecycle: a task transitions from PENDING to RUNNING with 1 tick,
        // then advances to 25, 50, 75, and completes at 100.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video_name");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the task should be RUNNING with progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the task should progress to 25, 50, 75, and reach progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that:
        // 1. Two tasks with the same desired name and format are correctly assigned safe names.
        // 2. Canceling a task halts its progress.

        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo-file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo-file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Check that the outputs are correctly assigned safe names and have a collision suffix when appropriate.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance task1 to progress 25, then cancel it.
        downloader.tick(); // PENDING -> RUNNING with progress 0
        downloader.tick(); // RUNNING with progress 25
        assertTrue(downloader.cancel(task1));

        // Verify that the canceled task remains cancelled with 25 progress on subsequent ticks.
        downloader.tick(); // No effect because task1 is canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify that the canceled task remains cancelled with 25 progress on later ticks.
        downloader.tick(); // No effect because task1 is canceled
        downloader.tick(); // No effect because task1 is canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify that the second task eventually advances and completes.
        // task2 is started on the third tick due to cancellation of task1,
        // then advances to 25, 50, 75, and completes at 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that the URL validation properly accepts valid URLs and rejects invalid ones.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http:example.com"));

        // Additional URL cases covered in this test for robustness.
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com/search?q=test&sort=date"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/.//../.."));
        assertFalse(Main.isValidUrl("http:example/.//../.."));
    }
}