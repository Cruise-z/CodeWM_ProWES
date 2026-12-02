import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks the entrypoint of main method
        Main.main(new String[]{});
        // No IOException expected, as main should return immediately without IO or external service usage
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle from start to completion of task
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demoFile");
        
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task = downloader.enqueue(request);

        // After 0 ticks, task should be PENDING
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        
        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());
        
        // After 2 ticks, task should be running at progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());
        
        // After 3 ticks, task should be running at progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());
        
        // After 4 ticks, task should be running at progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());
        
        // After 5 ticks, task should be COMPLETED at progress 100
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks the cancellation and the safe naming including collision suffix
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demoFile");
        
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/another.mp4", Main.Format.MP4, "demoFile");
        
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // After 0 ticks, task should be PENDING
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());

        // After 2 ticks, task should be running at progress 25
        downloader.tick();
        downloader.tick();
        assertEquals(25, task1.getProgress());
        
        // After cancelling task1, it should be frozen
        boolean cancellationResult = downloader.cancel(task1);
        assertTrue(cancellationResult);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        
        // Safe naming for task2
        String outputName1 = Main.generateSafeOutputName(request1);
        String outputName2 = Main.generateSafeOutputName(request2);
        
        // Check if output names with safe naming and collision suffix works as expected
        // task2 name would include suffix "_1" as "demoFile.mp4" already in use
        String expectedName2 = outputName1.replace(".", "_1.");
        
        // task2 name includes suffix "_1" as expected
        assertEquals(expectedName2 + Main.Format.MP4.toString().toLowerCase(Locale.ROOT), task2.getOutputName());

        // After 3 more tick, task2 status should be running at progress 0
        // as previous PENDING task(task1) is CANCELED and removed
        // New first-in-first-serve task(task2) should be running now
        downloader.tick();
        downloader.tick();
        downloader.tick();
        
        // After 6 total ticks, task2 status should be running at progress 25
        assertEquals(25, task2.getProgress());
        
        // After 7th total tick, task2 status should be running at progress 50
        downloader.tick();
        assertEquals(50, task2.getProgress());
        
        // After 8th total tick, task2 status should be running at progress 75
        downloader.tick();
        assertEquals(75, task2.getProgress());
        
        // After 9th total tick, task2 status should be COMPLETED at progress 100
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This tests checks the url validation rules
        // Valid urls
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host:4000/path/subPath"));
        assertTrue(Main.isValidUrl("https://host:4000/path/subPath?query=string"));
        assertTrue(Main.isValidUrl("https://host:4000/path/subPath?query=string#fragment"));
        assertTrue(Main.isValidUrl("https://host:4000/path/subPath?query=string&param=otherValue"));

        // Invalid urls
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));       // Missing host
        assertFalse(Main.isValidUrl("https:///"));           // Missing host
        assertFalse(Main.isValidUrl("https:"));              // Missing host
        assertFalse(Main.isValidUrl("https://////"));        // Missing host
        assertFalse(Main.isValidUrl("https::example.com"));  // Incorrect host
        assertFalse(Main.isValidUrl("htp://host"));          // Incorrect protocol
        assertFalse(Main.isValidUrl("htp://"));              // Incorrect protocol and missing host
        assertFalse(Main.isValidUrl("https:host"));          // Missing //
        assertFalse(Main.isValidUrl("https://////"));        // Missing host
        // Additional test cases
        assertFalse(Main.isValidUrl("https:///path"));       // Missing host
        assertFalse(Main.isValidUrl("https:///"));           // Missing host
        assertFalse(Main.isValidUrl("https://"));           // Missing host
        // Additional edge cases
        assertFalse(Main.isValidUrl("https:"));              // Incorrect protocol and missing host
        assertFalse(Main.isValidUrl("https::example.com"));  // Incorrect protocol
        assertFalse(Main.isValidUrl("htp://host"));          // Incorrect protocol
        assertFalse(Main.isValidUrl("htp://"));              // Incorrect protocol and missing host
        assertFalse(Main.isValidUrl("https:host"));          // Missing //
    }
}