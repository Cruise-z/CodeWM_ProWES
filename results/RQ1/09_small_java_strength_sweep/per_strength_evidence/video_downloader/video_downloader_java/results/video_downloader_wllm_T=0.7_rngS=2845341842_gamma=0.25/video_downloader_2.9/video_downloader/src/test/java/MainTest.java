import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[0]);
        // This test ensures that Main.main does not throw any exceptions and exits normally without side effects.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the task should be RUNNING with 0% progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks (total 5 ticks): the task should be COMPLETED with 100% progress
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe naming: the first task should have output name 'demo_file.mp4'
        // and the second task should have output name 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // After 1 tick: the first task should be RUNNING with 0% progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // After 1 more tick: the first task should have progress of 25%
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // After 1 more tick: the first task should remain CANCELED with 25% progress
        // and the second task should remain PENDING with 0% progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // After 1 more tick: the second task should become RUNNING with 0% progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 4 more ticks (total 5 ticks): the second task should be COMPLETED with 100% progress
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://example/.com"));
        assertFalse(Main.isValidUrl("http://example"));
        assertFalse(Main.isValidUrl("example.com"));
        assertFalse(Main.isValidUrl("http:example.com"));
    }
}