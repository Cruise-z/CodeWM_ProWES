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

        // After 1 tick, task1 should be RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // After 5 total ticks (1 start + 4 progress), task1 should be COMPLETED with progress 100
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();

        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // task1 should have a safe output name
        assertEquals("demo_file.mp4", task1.getOutputName());

        // task2 should have a safe output name with collision suffix
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Cancel task1 after reaching progress 25 (after 2 ticks)
        downloader.tick();
        downloader.tick();
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks should not increase task1's progress; status should remain CANCELED and progress should remain 25
        downloader.tick();
        downloader.tick();
        downloader.tick();

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 should start running after task1 is canceled and complete after 4 more ticks
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://."));
        assertFalse(Main.isValidUrl("http://example"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.co.uk"));
    }
}