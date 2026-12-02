import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and exits normally without side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks that a single task progresses from PENDING to RUNNING and finally COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING after enqueue.");
        
        downloader.tick(); // First tick, starts the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after one tick.");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick.");

        for (int i = 0; i < 4; i++) { // Next 4 ticks, progress to completion
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after five ticks.");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after five ticks.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe name handling.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task output name should be normalized.");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task output name should have a collision suffix.");

        downloader.tick(); // First tick, starts the first task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after one tick.");

        for (int i = 0; i < 1; i++) { // Tick until the task reaches 25% progress
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Task1 progress should be 25 after two ticks.");
        
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancel operation should be successful.");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel operation.");
        assertEquals(25, task1.getProgress(), "Task1 progress should be frozen at 25 after cancellation.");

        for (int i = 0; i < 5; i++) { // Tick to ensure task1 does not progress and task2 starts
            downloader.tick();
        }

        assertEquals(25, task1.getProgress(), "Task1 progress should remain at 25 after cancellation.");
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after task1 cancellation and five ticks.");
        assertEquals(0, task2.getProgress(), "Task2 progress should be 0 after starting to run.");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks that URL validation works as expected.
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be accepted.");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be accepted.");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should be rejected.");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should be rejected.");
    }
}