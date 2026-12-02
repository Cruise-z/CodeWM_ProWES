import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // A01 = public static void main(String[] args)
        Main.main(new String[0]); // This should execute without throwing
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
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demo file.mp4");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks: progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks: progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks: progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks: progress 100, status COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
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
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe naming: 'demo_file.mp4', 'demo_file_1.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Tick to start task1: RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        // Tick to advance task1 progress to 25
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // Cancel task1
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); // task1 was PENDING or RUNNING, should be cancelable
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); // status should be CANCELED
        assertEquals(25, task1.getProgress()); // progress should be frozen
        
        // Tick to ensure no progress for task1 and task2 advances
        downloader.tick();
        // task1 still canceled and stuck at progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); 
        assertEquals(25, task1.getProgress());
        
        // task2 now in RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); 
        assertEquals(0, task2.getProgress());
        
        // Tick to advance task2 progress to 25
        downloader.tick();
        assertEquals(25, task2.getProgress());
        
        // Tick to advance task2 progress to 50
        downloader.tick();
        assertEquals(50, task2.getProgress());
        
        // Tick to advance task2 progress to 75
        downloader.tick();
        assertEquals(75, task2.getProgress());
        
        // Tick to advance task2 progress to 100, completing it
        downloader.tick();
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus()); // status should be COMPLETED
    }

    @Test
    public void testUrlValidationRules() {
        // A10 = public static boolean isValidUrl(String url)

        // Valid cases
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("https://example.com/file.mp4"));
        assertTrue(Main.isValidUrl("https://user:pass@subdomain.example.com:8080/path?q=abc&d=xyz"));
        assertTrue(Main.isValidUrl("https://[2001:db8::1]:8443/"));
        assertTrue(Main.isValidUrl("https://localhost"));

        // Invalid cases
        assertFalse(Main.isValidUrl("ftp://example.com"));  // Invalid scheme
        assertFalse(Main.isValidUrl("https:///"));          // Missing host
        assertFalse(Main.isValidUrl("https://"));           // Missing host
        assertFalse(Main.isValidUrl("https:"));            // Missing host
        assertFalse(Main.isValidUrl("https:invalid-host"));  // Invalid host
        assertFalse(Main.isValidUrl("https://."));          // Invalid host
        assertFalse(Main.isValidUrl("https://.."));         // Invalid host
        assertFalse(Main.isValidUrl("https://..."));        // Invalid host
        assertFalse(Main.isValidUrl("https:// "));          // Invalid host
        assertFalse(Main.isValidUrl("https://host:"));       // Invalid port
        assertFalse(Main.isValidUrl("https://host:-80"));     // Invalid port
        assertFalse(Main.isValidUrl("https://host:65536"));   // Invalid port
    }
}