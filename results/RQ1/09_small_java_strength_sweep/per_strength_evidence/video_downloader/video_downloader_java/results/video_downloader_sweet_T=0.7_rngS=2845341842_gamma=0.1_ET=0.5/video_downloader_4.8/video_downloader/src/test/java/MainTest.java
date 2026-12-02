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
        task1 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "video1_output"));
        task2 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video2", Main.Format.WEBM, "video1_output"));
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Verify that main does not throw any exceptions and exits normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        assertNotNull(task1);
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());

        // First tick: should go from PENDING to RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Additional ticks: check progress increments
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

        // Verify that safe naming is applied correctly
        assertEquals("video1_output.mp4", task1.getOutputName());
        assertEquals("video1_output_1.webm", task2.getOutputName());

        // Progress lifecycle: cancel after first progress update
        downloader.tick();  // task1 becomes RUNNING with progress 0
        downloader.tick();  // task1 becomes 25%
        assertTrue(downloader.cancel(task1));

        // Verify that subsequent ticks do not increment frozen progress
        downloader.tick();  // task1 remains at 25%
        downloader.tick();  // task1 remains at 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Verify that subsequent pending task (task2) progresses correctly
        assertNotNull(task2);
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        downloader.tick();  // task2 becomes RUNNING with progress 0
        downloader.tick();  // task2 becomes 25%
        downloader.tick();  // task2 becomes 50%
        downloader.tick();  // task2 becomes 75%
        downloader.tick();  // task2 becomes 100%

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path/without/host"));
        assertFalse(Main.isValidUrl("http://")); // host is empty
    }
}