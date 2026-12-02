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
        // One start tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
        
        // Additional ticks increment progress to completion
        int[] expectedProgressValues = {25, 50, 75, 100};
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
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://host/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // Missing host
        assertFalse(Main.isValidUrl("https://."));    // Invalid host
        assertFalse(Main.isValidUrl("https://.."));   // Invalid host
        assertFalse(Main.isValidUrl("https:"));       // Missing scheme delimiter
    }
}