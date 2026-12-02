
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

        downloader.tick(); // task1 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // task1 becomes 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task1 becomes 50%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(50, task1.getProgress());

        downloader.tick(); // task1 becomes 75%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(75, task1.getProgress());

        downloader.tick(); // task1 becomes 100% and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        downloader.tick(); // task1 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // task1 becomes 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // task1 becomes CANCELED at progress 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 remains PENDING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 remains PENDING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 remains PENDING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 remains PENDING
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task2 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // task2 becomes 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task2 becomes 50%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task2 becomes 75%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task2 becomes 100% and COMPLETED
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path/without/host"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http://"));
    }

    @Test
    public void testSafeOutputNamingAndCollisionHandling() {
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }
}