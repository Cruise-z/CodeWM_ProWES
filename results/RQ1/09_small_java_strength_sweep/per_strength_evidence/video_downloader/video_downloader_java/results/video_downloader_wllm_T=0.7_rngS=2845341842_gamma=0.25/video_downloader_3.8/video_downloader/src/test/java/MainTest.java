
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[0]);
        // This test ensures that Main.main does not throw any exception and exits normally without any IO or external service usage.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: the single task is RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks: the single task is COMPLETED at progress 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue first task with desired name "demo_file" and format MP4.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with desired name "demo_file" and format MP4.
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe naming with collision suffix "_1" appended.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // After 1 tick: the first task starts RUNNING with 0% progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // After 1 more tick: the first task progresses to 25%.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel the first task at 25% progress.
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Progress of the canceled task remains frozen at 25%.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
            assertEquals(25, task1.getProgress());
        }

        // Verify that the second task starts only after the canceled task remains unadvanced.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
            assertEquals(i * 25, task2.getProgress());
        }

        // After 4 ticks since cancellation of the first task (including one tick to start task2):
        // task2 is expected to complete at progress 100.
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
    }
}