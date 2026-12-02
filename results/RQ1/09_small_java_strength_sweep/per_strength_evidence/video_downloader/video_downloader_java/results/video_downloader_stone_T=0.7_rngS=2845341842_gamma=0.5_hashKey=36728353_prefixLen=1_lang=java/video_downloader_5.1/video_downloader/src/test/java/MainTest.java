import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main should return normally without crashing or leaving persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        String url = "https://example.com";
        String desiredOutputName = "Demo file";
        Main.Format format = Main.Format.MP4;
        Main.DownloadRequest request = new Main.DownloadRequest(url, format, desiredOutputName);
        
        Main.Task task = downloader.enqueue(request);
        
        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());
        
        downloader.tick(); // Progress: 0 -> 25
        downloader.tick(); // Progress: 25 -> 50
        downloader.tick(); // Progress: 50 -> 75
        downloader.tick(); // Progress: 75 -> 100, status: COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        String url = "https://example.com";
        String desiredOutputName = "Demo file";
        String secondDesiredOutputName = "Demo file";
        
        Main.Format format = Main.Format.MP4;
        Main.DownloadRequest request1 = new Main.DownloadRequest(url, format, desiredOutputName);
        Main.DownloadRequest request2 = new Main.DownloadRequest(url, format, secondDesiredOutputName);
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);
        
        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress: 0 -> 25
        
        assertTrue(downloader.cancel(task1)); // Cancel the task while progress is 25
        
        downloader.tick(); // No progress change for task1, task2 transitions from PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress: 0 -> 25 for task2
        downloader.tick(); // Progress: 25 -> 50 for task2
        downloader.tick(); // Progress: 50 -> 75 for task2
        downloader.tick(); // Progress: 75 -> 100, status: COMPLETED for task2

        // Check task1 progress and status
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertTrue(task1.getOutputName() != null && !task1.getOutputName().endsWith("__1.mp4"));
        
        // Check task2 progress and status
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
        assertTrue(task2.getOutputName() != null && !task2.getOutputName().endsWith("__1.mp4"));
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); 
        assertTrue(Main.isValidUrl("http://host"));

        assertFalse(Main.isValidUrl("ftp://example.com")); 
        assertFalse(Main.isValidUrl("https:///")); 
        assertFalse(Main.isValidUrl("http:///")); 
        assertFalse(Main.isValidUrl("http:example.com")); 
        assertFalse(Main.isValidUrl("http:example./com"));
        assertFalse(Main.isValidUrl("http:/.com"));
        assertFalse(Main.isValidUrl("http:example..com"));
        assertFalse(Main.isValidUrl("http:.com"));
        assertFalse(Main.isValidUrl("http:example/.com"));
        assertFalse(Main.isValidUrl("http:example//.com"));
        assertFalse(Main.isValidUrl("http://")); 
    }
}