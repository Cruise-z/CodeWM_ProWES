import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertion needed as main should start and exit normally without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));
        assertNotNull(task);
        
        downloader.tick(); // First tick: should move task to RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // After another 4 ticks: should complete task with progress 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));
        Main.Task task2 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));

        assertNotNull(task1);
        assertNotNull(task2);

        // Verify output names with collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        boolean cancelled = downloader.cancel(task1);
        assertTrue(cancelled);  // Task1 should be cancelled
        
        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        // Verify task1 is cancelled and progress is frozen
        assertEquals(Main.TaskStatus.CANCELLED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify task2 is now running, after cancelling task1
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // Verify task2 is now completed
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}