import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not crash and returns normally
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING initially");

        downloader.tick(); // Task should become RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Progress should be 25
        assertEquals(25, task.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.tick(); // Progress should be 50
        assertEquals(50, task.getProgress(), "Progress should be 50 after 3 ticks");

        downloader.tick(); // Progress should be 75
        assertEquals(75, task.getProgress(), "Progress should be 75 after 4 ticks");

        downloader.tick(); // Progress should be 100 and task should be COMPLETED
        assertEquals(100, task.getProgress(), "Progress should be 100 after 5 ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming handles collisions
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have normalized output name 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have normalized output name 'demo_file_1.mp4'");

        downloader.tick(); // Task1 should become RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Progress should be 25
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        boolean cancelSuccess = downloader.cancel(task1);
        assertTrue(cancelSuccess, "Cancel should return true on successful cancellation");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Task2 should start running
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after 3 ticks");
        assertEquals(0, task2.getProgress(), "Progress should be 0 after 3 ticks");

        downloader.tick(); // Progress should be 25
        assertEquals(25, task2.getProgress(), "Progress should be 25 after 4 ticks");

        downloader.tick(); // Progress should be 50
        assertEquals(50, task2.getProgress(), "Progress should be 50 after 5 ticks");

        downloader.tick(); // Progress should be 75
        assertEquals(75, task2.getProgress(), "Progress should be 75 after 6 ticks");

        downloader.tick(); // Progress should be 100 and task should be COMPLETED
        assertEquals(100, task2.getProgress(), "Progress should be 100 after 7 ticks");
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after 7 ticks");
    }

    @Test
    public void testUrlValidationRules() {
        // This test checks URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL should pass validation");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL should pass validation");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL should fail validation");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL should fail validation");
    }
}