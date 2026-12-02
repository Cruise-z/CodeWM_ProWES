import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
        request2 = new Main.DownloadRequest("https://example.com", Main.Format.WEBM, "demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test simply checks that the main method runs without crashing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        
        downloader.tick(); // First tick: PENDING -> RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());
        
        downloader.tick(); // Second tick: RUNNING at 25%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());
        
        downloader.tick(); // Third tick: RUNNING at 50%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());
        
        downloader.tick(); // Fourth tick: RUNNING at 75%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());
        
        downloader.tick(); // Fifth tick: COMPLETED at 100%
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());  // Normalized safe name for first request
        assertEquals("demo_file_1.webm", task2.getOutputName());  // Safe name with collision suffix for second request
        
        downloader.tick(); // First tick: PENDING -> RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        
        downloader.tick(); // Second tick: RUNNING at 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());  // Progress is frozen upon cancellation
        
        downloader.tick(); // Tick with first task canceled
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());  // Next PENDING task starts
        assertEquals(0, task2.getProgress());
        
        downloader.tick(); // Second task progresses
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());
        
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());
        
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());
        
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("invalid_url"));
    }

    @Test
    public void testEnqueueWithInvalidUrl() {
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("invalid_url", Main.Format.MP4, "output.mp4")
        ));
    }
}