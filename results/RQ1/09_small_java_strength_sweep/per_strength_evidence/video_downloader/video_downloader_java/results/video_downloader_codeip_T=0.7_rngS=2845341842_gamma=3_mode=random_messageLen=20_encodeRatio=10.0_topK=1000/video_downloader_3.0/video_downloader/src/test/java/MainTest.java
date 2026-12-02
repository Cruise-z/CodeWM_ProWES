
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is expected to return normally with no IO, we do not expect any assertion other than successful execution
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should start in PENDING state");

        downloader.tick(); // Transition to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should transition to RUNNING after one tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after one tick");

        downloader.tick(); // Progress to 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING after second tick");
        assertEquals(25, task.getProgress(), "Task progress should be 25 after second tick");

        downloader.tick(); // Progress to 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING after third tick");
        assertEquals(50, task.getProgress(), "Task progress should be 50 after third tick");

        downloader.tick(); // Progress to 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should remain RUNNING after fourth tick");
        assertEquals(75, task.getProgress(), "Task progress should be 75 after fourth tick");

        downloader.tick(); // Complete
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should transition to COMPLETED after fifth tick");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after fifth tick");
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that cancellation freezes progress and safe naming collision handling works
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://another-example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task should have safe normalized name");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task should have a safe normalized name with suffix");

        downloader.tick(); // Transition first task to RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should transition to RUNNING after one tick");
        assertEquals(0, task1.getProgress(), "First task progress should be 0 after one tick");

        downloader.tick(); // Progress first task to 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task should remain RUNNING after second tick");
        assertEquals(25, task1.getProgress(), "First task progress should be 25 after second tick");

        assertTrue(downloader.cancel(task1), "Cancellation should succeed for the first task");
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "First task should transition to CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Cancelled task progress should remain at 25");

        downloader.tick(); // Should not affect the cancelled task, start second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should transition to RUNNING after one tick");
        assertEquals(0, task2.getProgress(), "Second task progress should be 0 after one tick");

        downloader.tick(); // Progress second task to 25
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should remain RUNNING after second tick");
        assertEquals(25, task2.getProgress(), "Second task progress should be 25 after second tick");

        downloader.tick(); // Progress second task to 50
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should remain RUNNING after third tick");
        assertEquals(50, task2.getProgress(), "Second task progress should be 50 after third tick");

        downloader.tick(); // Progress second task to 75
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Second task should remain RUNNING after fourth tick");
        assertEquals(75, task2.getProgress(), "Second task progress should be 75 after fourth tick");

        downloader.tick(); // Complete second task
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task should transition to COMPLETED after fifth tick");
        assertEquals(100, task2.getProgress(), "Second task progress should be 100 after fifth tick");
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation rules
        assertTrue(Main.isValidUrl("https://example.com"), "Valid URL https://example.com should pass");
        assertTrue(Main.isValidUrl("http://host"), "Valid URL http://host should pass");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL ftp://example.com should fail");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL https:// should fail");
        assertTrue(Main.isValidUrl("http://sub.host/path/to/resource"), "Valid URL http://sub.host/path/to/resource should pass");
        assertTrue(Main.isValidUrl("https://another-sub.domain.com?query=param&another=123#fragment"), "Valid URL https://another-sub.domain.com?query=param&another=123#fragment should pass");
    }
}