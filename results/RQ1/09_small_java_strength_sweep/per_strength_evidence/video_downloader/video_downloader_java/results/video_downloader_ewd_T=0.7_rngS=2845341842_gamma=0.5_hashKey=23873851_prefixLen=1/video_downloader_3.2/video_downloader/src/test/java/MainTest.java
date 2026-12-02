import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() starts and returns normally without throwing
        Main.main(new String[]{});
        // No assertions needed as long as main does not crash
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Arrange
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo_file.mp4");
        Main.Task task = downloader.enqueue(request);

        // Act and Assert: First tick starts the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Additional ticks increment progress to completion
        int[] expectedProgressValues = {25, 50, 75, 100};
        Main.TaskStatus expectedStatusAfterComplete = Main.TaskStatus.COMPLETED;
        for (int progress : expectedProgressValues) {
            downloader.tick();
            assertEquals(progress, task.getProgress());
        }

        // Final tick completes the task
        downloader.tick();
        assertEquals(expectedStatusAfterComplete, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // Arrange
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another_video", Main.Format.MP4, "demo file.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize output names and verify they are unique
        String expectedOutputName1 = "demo_file.mp4";
        String expectedOutputName2 = "demo_file_1.mp4";

        assertEquals(expectedOutputName1, task1.getOutputName());
        assertEquals(expectedOutputName2, task2.getOutputName());

        // Start task1 and advance to progress 25 then cancel it
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());
        
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should be frozen
        
        // Subsequent ticks should not affect canceled task
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // Second task should only start after cancellation and proceed
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        
        int[] expectedProgressValues = {0, 25, 50, 75, 100};
        Main.TaskStatus expectedStatusAfterComplete = Main.TaskStatus.COMPLETED;
        for (int progress : expectedProgressValues) {
            downloader.tick();
            assertEquals(progress, task2.getProgress());
        }

        // Final tick completes the task
        downloader.tick();
        assertEquals(expectedStatusAfterComplete, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://example.com/"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com:8080"));
        assertTrue(Main.isValidUrl("https://user:pass@example.com"));
        assertTrue(Main.isValidUrl("https://user:pass@subdomain.example.com:8443/path?q=v#fragment"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host:443/path?q=v#fragment"));
        assertTrue(Main.isValidUrl("https://host:443/path?q=v&k=m"));
        assertTrue(Main.isValidUrl("https://host:443/path?q=v&k=m&a=b"));
        assertTrue(Main.isValidUrl("https://host:443/path?q=v&k=m&a=b&c=d"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // No host
        assertFalse(Main.isValidUrl("https://"));    // No host
        assertFalse(Main.isValidUrl("https:"));     // No slashes or host
        assertFalse(Main.isValidUrl("https:invalid_url"));
        assertFalse(Main.isValidUrl("htp://example.com"));  // Incorrect scheme
        assertFalse(Main.isValidUrl("https:///path/to/resource"));  // No host
        assertFalse(Main.isValidUrl("https://.com"));  // No valid host
        assertFalse(Main.isValidUrl("https://..com"));  // No valid host
        assertFalse(Main.isValidUrl("https:///com"));  // No valid host
        assertFalse(Main.isValidUrl("https:///com/"));  // No valid host
        assertFalse(Main.isValidUrl("https://.example.com"));  // No valid subdomain
        assertFalse(Main.isValidUrl("https:///example.com"));  // No valid host
        assertFalse(Main.isValidUrl("https://host:"));  // No valid port
        assertFalse(Main.isValidUrl("https://host:/"));  // No valid port
        assertFalse(Main.isValidUrl("https://host:invalid_port"));  // No valid port
        assertFalse(Main.isValidUrl("https://host:-8443/path?q=v#fragment"));  // Invalid port
        assertFalse(Main.isValidUrl("https://host:65536/path?q=v#fragment"));  // Invalid port
        assertFalse(Main.isValidUrl("https://host:443/path#fragment"));  // No query
        assertFalse(Main.isValidUrl("https://host:443/path?q"));  // No equal sign in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k"));  // No equal sign in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k="));  // No value in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k=m&a"));  // No equal sign in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k=m&a="));  // No value in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k=m&a=b&c"));  // No equal sign in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k=m&a=b&c="));  // No value in query
        assertFalse(Main.isValidUrl("https://host:443/path?q=v&k=m&a=b&c=d#fragment"));  // Valid, included for completeness
        assertFalse(Main.isValidUrl("https:///host:443/path?q=v&k=m&a=b&c=d#fragment"));  // No valid host
        assertFalse(Main.isValidUrl("https://////"));  // No valid URL structure
    }
}