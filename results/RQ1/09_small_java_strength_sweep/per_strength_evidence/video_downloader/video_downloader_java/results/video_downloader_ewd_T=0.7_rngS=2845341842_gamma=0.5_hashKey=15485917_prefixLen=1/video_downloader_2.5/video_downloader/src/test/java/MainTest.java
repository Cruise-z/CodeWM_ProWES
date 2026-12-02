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

        downloader.tick(); // First tick: task goes to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: progress becomes 25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: progress becomes 50
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: progress becomes 75
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: progress becomes 100, status changes to COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First tick: task1 goes to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 progress becomes 25
        assertEquals(25, task1.getProgress());

        boolean cancellationSuccess = downloader.cancel(task1);
        assertTrue(cancellationSuccess); // Task1 should be successfully canceled

        downloader.tick(); // Third tick: no progress change for task1, task2 starts
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress remains frozen
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: task2 progress becomes 25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 progress becomes 50
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 progress becomes 75
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 progress becomes 100, status changes to COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Verify safe output naming: 'demo_file.mp4' and 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "https://example.com should be valid");
        assertTrue(Main.isValidUrl("http://host"), "http://host should be valid");
        assertFalse(Main.isValidUrl("ftp://example.com"), "ftp://example.com should be invalid");
        assertFalse(Main.isValidUrl("https://"), "https:// should be invalid");
    }
}