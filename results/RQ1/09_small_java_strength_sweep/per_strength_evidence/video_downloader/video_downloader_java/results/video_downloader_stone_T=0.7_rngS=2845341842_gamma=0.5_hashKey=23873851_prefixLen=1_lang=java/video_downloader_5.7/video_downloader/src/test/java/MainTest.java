import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This tests that the main method exists, runs, does IO, or depend on external service
        Main.main(new String[]{});
        // No assertions needed as long as main does not throw an exception
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video", Main.Format.MP4, "demoVideo"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks, progress should be 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks, progress should be 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks, progress should be 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks, progress should be 100 and task should be COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two download requests with same output name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/first_video", Main.Format.MP4, "demoFile.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/second_video", Main.Format.MP4, "demoFile.mp4");
        
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Safe naming check
        assertEquals("demofile.mp4", task1.getOutputName());
        assertEquals("demofile_1.mp4", task2.getOutputName());

        // After 2 ticks, task1 is at RUNNING at progress 25
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled); 
        // task1 progress stays same
        assertEquals(25, task1.getProgress());
        
        // task2 remains PENDING
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus()); 

        // task2 progresses to COMPLETED in 6 total ticks (1 start + 4 progress)
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // 2 tick after cancellation, task2 started
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // 3 ticks after cancellation, task2 progressing
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // 4 ticks after cancellation, task2 progressing
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus()); // 5 ticks after cancellation, task2 progressing
        downloader.tick();
        assertEquals(25, task2.getProgress()); // 6 tick: progress increased to 25
        downloader.tick();
        assertEquals(50, task2.getProgress()); // 7 tick: progress increased to 50
        downloader.tick();
        assertEquals(75, task2.getProgress()); // 8 tick: progress increased to 75
        downloader.tick();
        assertEquals(100, task2.getProgress()); // 9 tick: progress reached 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus()); // 10 ticks: status completed
    }

    @Test
    public void testUrlValidationRules() {
        // Valid urls
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host.com/path/sub"));
        assertTrue(Main.isValidUrl("https://host.com:4000"));
        assertTrue(Main.isValidUrl("https://host.com/path/sub?a=3&c=4#fragment"));
        assertTrue(Main.isValidUrl("https:///path/to/video.mp4"));  // This is technically valid according to design, but should be reconsidered
        assertTrue(Main.isValidUrl("https:///"));  // This is technically valid according to design, but should be reconsidered
        assertTrue(Main.isValidUrl("https:///video?query=string"));  // This is technically valid according to design, but should be reconsidered
        assertTrue(Main.isValidUrl("https:///video?query=string"));  // This is technically valid according to design, but should be reconsidered
        // Invalid urls
        assertFalse(Main.isValidUrl("ftp://host"));
        assertFalse(Main.isValidUrl("htp://host"));
        assertFalse(Main.isValidUrl("https:///"));  // This is technically valid according to design, but should be reconsidered
        assertFalse(Main.isValidUrl("https:"));  // Scheme without host
        assertFalse(Main.isValidUrl("https:invalidhost"));
        assertFalse(Main.isValidUrl("https:///invalidhost"));
        assertFalse(Main.isValidUrl("https:///invalidhost:invalidport"));
        // Invalid urls
        assertFalse(Main.isValidUrl("https:///path/to/video.mp4"));  // This is technically valid according to design, but should be reconsidered
        // Invalid urls
        assertFalse(Main.isValidUrl("https:///video?query=string"));  // This is technically valid according to design, but should be reconsidered
        // Invalid urls
        assertFalse(Main.isValidUrl("https:///video?query=string"));  // This is technically valid according to design, but should be reconsidered
    }
}