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
        // Ensures the main method runs without exceptions
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // Initially, task1 should be PENDING
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());

        // First tick: task1 becomes RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Second tick: task1 progress becomes 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Third tick: task1 progress becomes 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(50, task1.getProgress());

        // Fourth tick: task1 progress becomes 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(75, task1.getProgress());

        // Fifth tick: task1 becomes COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // task1 starts RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 progress becomes 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should start RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // task2 progress becomes 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // task2 progress becomes 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        // task2 progress becomes 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        // task2 becomes COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe naming with collision handling
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}