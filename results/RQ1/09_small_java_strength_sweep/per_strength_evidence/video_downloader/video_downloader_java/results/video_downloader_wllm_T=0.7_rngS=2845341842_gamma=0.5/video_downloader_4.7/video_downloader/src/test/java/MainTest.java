
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Downloader downloader;

    @BeforeEach
    public void setUp() {
        this.downloader = new Main.Downloader();
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If we reach here, Main.main did not crash.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick: task should be RUNNING with 0 progress.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After 1 tick task should be in RUNNING status.");
        assertEquals(0, task.getProgress(), "After 1 tick task should have a progress of 0.");

        // After 2 ticks: progress should be 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After 2 ticks task should be in RUNNING status.");
        assertEquals(25, task.getProgress(), "After 2 ticks task should have a progress of 25.");

        // After 3 ticks: progress should be 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After 3 ticks task should be in RUNNING status.");
        assertEquals(50, task.getProgress(), "After 3 ticks task should have a progress of 50.");

        // After 4 ticks: progress should be 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "After 4 ticks task should be in RUNNING status.");
        assertEquals(75, task.getProgress(), "After 4 ticks task should have a progress of 75.");

        // After 5 ticks: progress should be 100 and status should be COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "After 5 ticks task should be in COMPLETED status.");
        assertEquals(100, task.getProgress(), "After 5 ticks task should have a progress of 100.");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File.MP4"
        );
        Main.Task firstTask = downloader.enqueue(firstRequest);
        assertEquals("demo_file.mp4", firstTask.getOutputName(), "First task should have normalized name as demo_file.mp4");

        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File.MP4"
        );
        Main.Task secondTask = downloader.enqueue(secondRequest);
        assertEquals("demo_file_1.mp4", secondTask.getOutputName(), "Second task should have normalized name as demo_file_1.mp4 due to collision.");

        // Start first task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus(), "After tick task should be in RUNNING status.");
        assertEquals(0, firstTask.getProgress());

        // Progress first task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus(), "After tick task should be in RUNNING status.");
        assertEquals(25, firstTask.getProgress());

        // Cancel first task (one tick)
        assertTrue(downloader.cancel(firstTask), "Cancellation of first task should be successful.");
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus(), "After cancellation first task should be in CANCELED status.");
        assertEquals(25, firstTask.getProgress(), "Progress of first task should remain at 25 after cancellation.");

        // Start second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus(), "After tick second task should be in RUNNING status.");
        assertEquals(0, secondTask.getProgress());

        // Progress second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus(), "After tick second task should be in RUNNING status.");
        assertEquals(25, secondTask.getProgress());

        // Progress second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus(), "After tick second task should be in RUNNING status.");
        assertEquals(50, secondTask.getProgress());

        // Progress second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus(), "After tick second task should be in RUNNING status.");
        assertEquals(75, secondTask.getProgress());

        // Complete second task (one tick)
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus(), "After tick second task should be in COMPLETED status.");
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https URL with host only should pass validation");
        assertTrue(Main.isValidUrl("http://example"), "Valid http URL with host only should pass validation");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid URL scheme ftp should fail validation");
        assertFalse(Main.isValidUrl("https://"), "Invalid URL without host should fail validation");
        assertTrue(Main.isValidUrl("http://example/video"), "Valid URL with path should pass validation");
        assertTrue(Main.isValidUrl("https://example/video/path/to/resource"), "Valid https URL with complex path should pass validation");
    }
}