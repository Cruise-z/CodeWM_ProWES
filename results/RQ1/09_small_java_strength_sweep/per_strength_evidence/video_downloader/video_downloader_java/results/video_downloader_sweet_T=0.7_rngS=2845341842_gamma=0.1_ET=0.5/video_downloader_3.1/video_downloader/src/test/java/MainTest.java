import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Downloader downloader;
    private Main.Task task1;
    private Main.Task task2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        task1 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "demo_file.mp4"));
        task2 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video2", Main.Format.MP4, "demo_file.mp4"));
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Ensures main does not throw any exceptions and exits normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // task1 becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Progress to 50%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(50, task1.getProgress());

        downloader.tick(); // Progress to 75%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(75, task1.getProgress());

        downloader.tick(); // Progress to 100%, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        downloader.tick(); // task1 becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        downloader.tick(); // Progress to 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen at 25%

        downloader.tick(); // task2 becomes RUNNING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // task2 progress to 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task2 progress to 50%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task2 progress to 75%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task2 progress to 100%, COMPLETED
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(100, task2.getProgress());

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://example.com/invalid space"));
    }
}