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

        // After 1 tick, task1 becomes RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Progress increments on each tick
        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(50, task1.getProgress());

        downloader.tick();
        assertEquals(75, task1.getProgress());

        // After 4 more ticks, task1 becomes COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // task1 starts as PENDING
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());

        // task2 starts as PENDING with a modified name due to collision
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // task1 becomes RUNNING with progress 0 after first tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 advances to progress 25 after second tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1 after reaching progress 25
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 remains CANCELED and progress does not change on subsequent ticks
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 starts as PENDING and becomes RUNNING with progress 0 after fifth tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // task2 advances to progress 25 after sixth tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // task2 advances to progress 50 after seventh tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        // task2 advances to progress 75 after eighth tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        // task2 becomes COMPLETED after ninth tick
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/video"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}