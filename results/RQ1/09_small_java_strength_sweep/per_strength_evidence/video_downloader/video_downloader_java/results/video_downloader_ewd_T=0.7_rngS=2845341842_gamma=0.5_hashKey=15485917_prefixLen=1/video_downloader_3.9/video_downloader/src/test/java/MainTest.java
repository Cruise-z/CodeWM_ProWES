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
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: task goes to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // After 5 total ticks: status COMPLETED, progress is 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // First task starts
        downloader.tick();
        assertFalse(downloader.cancel(task1)); // Cannot cancel running task

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(75, task1.getProgress());

        downloader.tick();
        assertFalse(downloader.cancel(task1)); // Cannot cancel running task

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        assertFalse(downloader.cancel(task1)); // Task1 is already completed

        assertTrue(downloader.cancel(task1)); // Task1 is already completed

        // Task1 is now completed and cannot be cancelled again
        assertFalse(downloader.cancel(task1));

        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());

        // Task1 is already completed so the next task starts after one tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // Task2 is now completed and progress is 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check safe name collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}