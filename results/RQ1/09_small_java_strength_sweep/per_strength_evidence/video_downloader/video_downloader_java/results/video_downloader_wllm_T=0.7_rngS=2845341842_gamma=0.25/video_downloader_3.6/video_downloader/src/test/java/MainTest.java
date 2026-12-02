
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test checks that Main.main does not throw any exception and exits normally without side effects.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the single task should be RUNNING with 0 progress
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, progress should go through 25, 50, 75, and reach 100 at the 4th tick
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        }
        assertEquals(100, task.getProgress());

        // After 5 total ticks, the status should be COMPLETED and the queue should have no active task
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertFalse(downloader.cancel(task));
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue first task with desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);

        // Enqueue second task with the same name and format
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        // Verify that the output names are correctly normalized and handle name collision
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance task 1 to progress 25
        downloader.tick();  // Running
        downloader.tick();  // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task 1 after reaching progress 25
        assertTrue(downloader.cancel(task1));

        // Verify task 1 is canceled and progress is frozen at 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Advance queue to ensure that the canceled task does not advance and the next task starts
        downloader.tick();  // No effect for CANCELED task; advances task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Finish task 2
        for (int i = 0; i < 4; i++) {
            downloader.tick();
            assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        }
        downloader.tick();  // Progress 100 and completes task2
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Verify task 1 is still CANCELED at progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("http:example/.com"));
        assertFalse(Main.isValidUrl("http:examplecom/"));
    }
}