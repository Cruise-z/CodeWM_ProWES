import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // No exception thrown, normal return
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // A02 = public Downloader()
        // A06 = public DownloadRequest(String url, Main.Format format, String desiredOutputName)
        // A03 = public Main.Task enqueue(Main.DownloadRequest request)
        // A04 = public void tick()
        // A07 = public Main.TaskStatus getStatus()
        // A08 = public int getProgress()

        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demoFile");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks, task should be at progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks, task should be at progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks, task should be at progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks, task should be COMPLETED at progress 100
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // A02 = public Downloader()
        // A06 = public DownloadRequest(String url, Main.Format format, String desiredOutputName)
        // A03 = public Main.Task enqueue(Main.DownloadRequest request)
        // A04 = public void tick()
        // A05 = public boolean cancel(Main.Task task)
        // A09 = public String getOutputName()
        // A07 = public Main.TaskStatus getStatus()
        // A08 = public int getProgress()

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize output names according to A09
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Tick to run the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Tick to advance task1 to progress 25
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        boolean cancellationResult = downloader.cancel(task1);
        assertTrue(cancellationResult);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen

        // Subsequent tick does not increase task1 progress
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Second task should remain PENDING
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        
        // Tick to run the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // Advance task2 to COMPLETED
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // A10 = public static boolean isValidUrl(String url)

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // No host
        assertFalse(Main.isValidUrl("htp://example.com")); // Invalid scheme
        assertFalse(Main.isValidUrl("https://")); // No host
        assertFalse(Main.isValidUrl("http://")); // No host
        assertFalse(Main.isValidUrl("https:")); // No host
        assertFalse(Main.isValidUrl("http:")); // No host
    }
}