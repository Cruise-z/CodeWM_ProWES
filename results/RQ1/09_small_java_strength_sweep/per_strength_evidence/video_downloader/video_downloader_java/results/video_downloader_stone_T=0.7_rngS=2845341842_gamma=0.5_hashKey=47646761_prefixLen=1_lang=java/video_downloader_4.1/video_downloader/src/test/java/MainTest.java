import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");
        assertEquals("video.mp4", task.getOutputName(), "Task output name should be video.mp4");

        downloader.tick(); // Move to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after 1 tick");

        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Increase progress
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Task 1 output name should be demo_file.mp4");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task 2 output name should be demo_file_1.mp4");

        downloader.tick(); // Move task1 to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task 1 status should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Task 1 progress should be 0 after 1 tick");

        downloader.tick(); // Increase progress to 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task 1 status should still be RUNNING after 2 ticks");
        assertEquals(25, task1.getProgress(), "Task 1 progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Canceling task1 should return true");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task 1 progress should be frozen at 25 after cancel");

        for (int i = 0; i < 5; i++) {
            downloader.tick(); // Advance to ensure task1 stays CANCELED
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should still be CANCELED after further ticks");
        assertEquals(25, task1.getProgress(), "Task 1 progress should still be frozen at 25 after further ticks");

        assertEquals(Main.TaskStatus.PENDING, task2.getStatus(), "Task 2 status should be PENDING after task1 cancel");
        assertEquals(0, task2.getProgress(), "Task 2 progress should be 0 after task1 cancel");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Task 2 output name should still be demo_file_1.mp4");

        downloader.tick(); // Move task2 to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task 2 status should be RUNNING after 6 ticks (1 tick for task1 cancel, 5 ticks for task2)");

        for (int i = 0; i < 4; i++) {
            downloader.tick(); // Increase progress to 100%
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task 2 status should be COMPLETED after 10 ticks (1 tick for task1 cancel, 9 ticks for task2)");
        assertEquals(100, task2.getProgress(), "Task 2 progress should be 100 after 10 ticks (1 tick for task1 cancel, 9 ticks for task2)");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should be recognized");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should be recognized");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should be rejected");
        assertFalse(Main.isValidUrl("https:///"), "Invalid URL https:/// should be rejected");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL http:/ should be rejected");
        assertFalse(Main.isValidUrl(""), "Invalid URL empty string should be rejected");
        assertFalse(Main.isValidUrl(null), "Invalid URL null should be rejected");
    }
}