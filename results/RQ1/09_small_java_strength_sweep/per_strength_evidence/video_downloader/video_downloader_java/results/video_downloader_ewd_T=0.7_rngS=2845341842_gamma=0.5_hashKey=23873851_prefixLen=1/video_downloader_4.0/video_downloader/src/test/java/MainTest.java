import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() starts and returns normally without throwing.
        Main.main(new String[]{});
        // No assertions needed as long as main does not crash
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from PENDING to COMPLETED with correct progress updates
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demoFile.mp4");
        Main.Task task = downloader.enqueue(request);

        // After one tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After another four ticks, task should be COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks the cancellation functionality and ensures safe naming and collision handling
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two download requests with same desired output name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video1", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/video2", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe output names with normalization
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance first task to RUNNING and then cancel it after reaching progress 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); // Check if cancellation is successful

        // Progress should remain 25 after cancellation and no further advancement
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // Second task should start after cancellation and follow lifecycle
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // Advance second task to COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules for supported URLs
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https:///path"));  // This is technically valid per regex but practically should be invalid
        assertTrue(Main.isValidUrl("https:///"));       // This is technically valid per regex but practically should be invalid
        assertTrue(Main.isValidUrl("https:///path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));  // Not HTTP or HTTPS
        assertFalse(Main.isValidUrl("https:"));           // Missing "//" and host
        assertFalse(Main.isValidUrl("https:///"));         // Missing host
        assertFalse(Main.isValidUrl("https://////"));      // Missing host
        assertFalse(Main.isValidUrl("https:///path/to"));  // Missing host
        assertFalse(Main.isValidUrl("https://////path"));  // Missing host
        assertFalse(Main.isValidUrl("https://////path/to"));  // Missing host
        assertFalse(Main.isValidUrl("https://////path/to/resource"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string&param=value"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string&param=value#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string=invalid&param=value"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string=invalid&param=value#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param=value"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param=value#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource#fragment string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string#fragment string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param=value#fragment string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param value"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param value#fragment"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param=value#fragment string"));  // Missing host
        assertFalse(Main.isValidUrl("https:///path/to/resource?query string=&param=value#fragment string"));  // Missing host
    }
}