import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertions needed as main should return normally without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "demoFile.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        // After one tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After total five ticks (1 start + 4 progress), status should be COMPLETED and progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "demo file.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video.mp4",
                Main.Format.MP4,
                "demo file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // After one tick, task1 should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        // After another tick (total 2 ticks), progress should be 25 and then task1 is CANCELED
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        boolean cancellationSuccessful = downloader.cancel(task1);
        assertTrue(cancellationSuccessful); 
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus()); 
        assertEquals(25, task1.getProgress()); // Progress should be frozen
        
        // After another tick (total 3 ticks), no task should be running as task1 is CANCELED
        downloader.tick();
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus()); 
        
        // Enqueue another tick (total 4 ticks) to move to STARTING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); 
        assertEquals(0, task2.getProgress());
        
        // Additional ticks (total ticks should be 6 to complete)
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // task2 completed
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus()); 
        assertEquals(100, task2.getProgress()); 
        
        // Verify safe naming and collision suffix 
        List<String> outputNames = List.of(task1.getOutputName(), task2.getOutputName());
        assertTrue(outputNames.contains("demo_file.mp4")); 
        assertTrue(outputNames.contains("demo_file_1.mp4")); 
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/video.mp4"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host:8080/path/to/video.mp4"));
        assertTrue(Main.isValidUrl("https://host:8080/?query=string"));
        assertTrue(Main.isValidUrl("https://host:8080/path/to/video.mp4#fragment"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("http://host:80/path/to/video.mp4"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path/to/video.mp4")); // Missing host
        assertFalse(Main.isValidUrl("https:///"));                  // Missing host
        assertFalse(Main.isValidUrl("https:"));                    // Missing host
        assertFalse(Main.isValidUrl("https://////"));              // Missing host
        assertFalse(Main.isValidUrl("https://////path/to/video.mp4")); // Missing host
        assertFalse(Main.isValidUrl("htp://host"));
        assertFalse(Main.isValidUrl("httpp://host"));
        assertFalse(Main.isValidUrl("https://////path/to/video.mp4")); // Missing host
        assertFalse(Main.isValidUrl("https://////path/to/video.mp4")); // Missing host
        assertFalse(Main.isValidUrl("https://////path/to/video.mp4")); // Missing host
    }

}