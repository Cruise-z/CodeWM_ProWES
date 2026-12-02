import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "Demo File.mp4");
        request2 = new Main.DownloadRequest("http://example.com/video2", Main.Format.WEBM, "Demo File.webm");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This test simply checks that the main method completes without throwing any exceptions.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: RUNNING at progress 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: RUNNING at progress 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: RUNNING at progress 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: RUNNING at progress 100 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request1); // Same desired name

        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());  // Normalized name
        assertEquals("demo_file_1.mp4", task2.getOutputName()); // Normalized name with collision suffix

        downloader.tick(); // First tick: task1 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 progresses to 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        boolean canceled = downloader.cancel(task1); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(true, canceled);

        downloader.tick(); // Third tick: task1 remains CANCELED; task2 becomes RUNNING at progress 0
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: task2 progresses to 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 progresses to 50
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 progresses to 75
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 progresses to 100 -> COMPLETED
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
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://"));  // Host is empty
        assertFalse(Main.isValidUrl(""));       // Empty URL
        assertFalse(Main.isValidUrl("invalid"));  // Missing scheme
        assertFalse(Main.isValidUrl("http:///")); // Missing host

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "video.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("https://", Main.Format.MP4, "video.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("invalid", Main.Format.MP4, "video.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("", Main.Format.MP4, "video.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http://", Main.Format.MP4, "video.mp4")));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(new Main.DownloadRequest("http:///", Main.Format.MP4, "video.mp4")));
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true but was false");
        }
    }

    private void assertFalse(boolean condition) {
        assertTrue(!condition);
    }
}