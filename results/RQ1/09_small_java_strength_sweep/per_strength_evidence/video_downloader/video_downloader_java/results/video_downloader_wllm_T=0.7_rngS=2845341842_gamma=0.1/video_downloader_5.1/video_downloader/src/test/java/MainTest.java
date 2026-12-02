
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

        // First tick: task1 becomes RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Additional ticks to complete the task (2, 3, 4 for 25, 50, 75 progress increments)
        downloader.tick();
        assertEquals(25, task1.getProgress());
        downloader.tick();
        assertEquals(50, task1.getProgress());
        downloader.tick();
        assertEquals(75, task1.getProgress());
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertNotNull(task1);
        assertNotNull(task2);

        // task1 becomes RUNNING with progress 0 at tick 1
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 becomes progressed to 25 at tick 2
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1 after reaching progress 25
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 will move to RUNNING with progress 0 at tick 4 after skipping task1 as it's CANCELLED
        downloader.tick(); // task1 remains cancelled
        downloader.tick(); // task2 becomes RUNNING with progress 0
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // task2 will move to progress increments 25, 50, 75 before going COMPLETED at tick 9
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Verify safe normalization for naming collision prevention
        assertEquals("demo_file_1.mp4", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("http://example.com"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?query=param"));

        assertTrue(Main.isValidUrl("https://example.com"));

        assertFalse(Main.isValidUrl("http://")); // host not specified
        assertFalse(Main.isValidUrl("http://example")); // host not specified fully
        assertFalse(Main.isValidUrl("http:///path/without/hostname"));

        assertFalse(Main.isValidUrl("ftp://example.com")); // unsupported scheme
    }
}