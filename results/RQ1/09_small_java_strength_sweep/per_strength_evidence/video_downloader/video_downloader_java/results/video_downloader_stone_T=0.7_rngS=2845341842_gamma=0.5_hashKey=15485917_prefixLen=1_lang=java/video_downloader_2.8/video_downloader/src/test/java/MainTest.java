import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertion needed as long as main() returns without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: task goes to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress 25%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress 50%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress 75%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress 100%, task completes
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

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: task1 goes to RUNNING
        downloader.tick(); // Second tick: task1 progress 25%

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen at 25%

        downloader.tick(); // Tick: No change for task1, task2 becomes RUNNING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // task1 progress stays at 25%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress()); // task2 starts at progress 0

        downloader.tick(); // task2 progress 25%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task2 progress 50%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task2 progress 75%
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task2 completed
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // task1 progress stays frozen at 25%
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
    }
}