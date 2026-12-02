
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
        assertNotNull(task1);

        // task1 starts, first tick becomes RUNNING with progress = 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 advances every 4 subsequent ticks
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertNotNull(task1);
        assertNotNull(task2);

        // task1 starts, first tick becomes RUNNING with progress = 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 advances 1 tick, progress = 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 is canceled after reaching progress = 25
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen on cancellation

        // task2 will start as the first RUNNING task with safe naming
        assertNotNull(task2);

        // task2 advances every 4 subsequent ticks
        downloader.tick(); // task2 starts, first tick becomes RUNNING with progress = 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe naming according to given normalization
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path_only_without_host"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://example.com "));
        assertFalse(Main.isValidUrl("http://example.com "));
        assertFalse(Main.isValidUrl("http://example,.com/segment"));
    }
}