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
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));
        Main.Task task2 = downloader.enqueue(new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo_file"));

        assertEquals("demo_file.mp4", task1.getOutputName(), "First task's output name should be 'demo_file.mp4'");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Second task's output name should be 'demo_file_1.mp4'");

        downloader.tick();
        downloader.tick();

        assertTrue(downloader.cancel(task1));

        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertFalse(downloader.cancel(task1), "Cannot cancel an already CANCELLED task");

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "https://example.com should be valid URL");
        assertTrue(Main.isValidUrl("http://host"), "http://host should be valid URL");
        assertFalse(Main.isValidUrl("ftp://example.com"), "ftp://example.com should be invalid URL");
        assertFalse(Main.isValidUrl("https://"), "https:// should be invalid URL");
    }
}