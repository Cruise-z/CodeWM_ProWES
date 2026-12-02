import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertion needed as main should start and return without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "video"));

        assertFalse(task.getStatus() == Main.TaskStatus.RUNNING, "Initial task should be PENDING");

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "First tick should start the task as RUNNING at progress 0");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Five total ticks should complete the task");
        assertEquals(100, task.getProgress(), "Completed task's progress should be 100%");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));
        Main.Task task2 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task's output name should be normalized");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task's output name with collision should have suffix '_1'");

        downloader.tick();
        downloader.tick();

        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "First task after 2 ticks should be RUNNING at progress 25");
        assertEquals(25, task1.getProgress(), "First task's progress after 2 ticks should be 25%");

        boolean cancelSuccess = downloader.cancel(task1);
        assertTrue(cancelSuccess, "Cancel should succeed for a RUNNING task");

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Canceled task's status should be CANCELLED");
        assertEquals(25, task1.getProgress(), "Canceled task's progress should be frozen at 25%");

        assertFalse(downloader.cancel(task1), "Cancel should fail for a CANCELLED task");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Second task after ticks should be COMPLETED");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "https://example.com should be valid URL");
        assertTrue(Main.isValidUrl("http://host"), "http://host should be valid URL");
        assertFalse(Main.isValidUrl("ftp://example.com"), "ftp://example.com should be invalid URL");
        assertFalse(Main.isValidUrl("https://"), "https:// without host should be invalid URL");
    }
}