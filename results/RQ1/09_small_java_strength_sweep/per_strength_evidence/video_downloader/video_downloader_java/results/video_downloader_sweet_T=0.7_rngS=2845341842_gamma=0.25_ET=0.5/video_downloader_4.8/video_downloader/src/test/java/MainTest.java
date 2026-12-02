import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main does not return anything and does not produce IO or side effects.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the single task is RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks: status is COMPLETED and progress is 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        // After 1 tick: the first task starts with 0 progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // After 1 more tick: the first task progresses to 25.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task. Progress and status should freeze.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // After 4 more ticks: the canceled task remains cancelled with 25 progress.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // After 4 ticks to start task2, progress increases from 0 to 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify task output names.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("http:example.com/path"));
        assertFalse(Main.isValidUrl("http:example/.com/path"));
        assertFalse(Main.isValidUrl("http:/.com/path"));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:/."));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("http:/."));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:example/."));
        assertFalse(Main.isValidUrl("https:///path"));
    }
}