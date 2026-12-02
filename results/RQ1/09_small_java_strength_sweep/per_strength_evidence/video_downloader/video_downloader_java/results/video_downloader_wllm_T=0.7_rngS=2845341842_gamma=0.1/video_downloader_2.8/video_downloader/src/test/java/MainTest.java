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

        // Progress increments on each tick until 100, where it should be COMPLETED
        downloader.tick(); // 25%
        assertEquals(25, task1.getProgress());

        downloader.tick(); // 50%
        assertEquals(50, task1.getProgress());

        downloader.tick(); // 75%
        assertEquals(75, task1.getProgress());

        downloader.tick(); // 100%
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // task1 starts as PENDING
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());

        // task1 becomes RUNNING after 1 tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());

        // task1 progresses to 25% after 2 ticks
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // task1 gets canceled after reaching 25%
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 remains cancelled and at 25% progress on subsequent ticks
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2, which was enqueued after task1, should have a safe output name collision resolution
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // task2 starts as PENDING
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // task2 becomes RUNNING after task1 is canceled and 1 more tick
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // task2 progresses to 100% after 4 more ticks
        downloader.tick(); // 25%
        downloader.tick(); // 50%
        downloader.tick(); // 75%
        downloader.tick(); // 100%
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
    }
}