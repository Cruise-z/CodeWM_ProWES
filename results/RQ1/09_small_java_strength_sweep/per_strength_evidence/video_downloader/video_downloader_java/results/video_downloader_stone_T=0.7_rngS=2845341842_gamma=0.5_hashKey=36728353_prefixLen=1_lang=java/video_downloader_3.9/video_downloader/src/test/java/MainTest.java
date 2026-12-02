import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com/video", Main.Format.MP4, "Demo File");
        request2 = new Main.DownloadRequest("https://example.com/video", Main.Format.WEBM, "Demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If this method returns without throwing, it passes the test.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        
        downloader.tick(); // PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress to 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress to 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress to 100%, status to COMPLETED
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // PENDING -> RUNNING
        downloader.tick(); // Progress to 25%
        assertTrue(downloader.cancel(task1));

        downloader.tick(); // No progress change for task1, task2 should stay PENDING
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(0, task2.getProgress());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        downloader.tick(); // task2 should start running
        assertEquals(25, task2.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());

        downloader.tick(); // task2 progress 50%
        downloader.tick(); // task2 progress 75%
        downloader.tick(); // task2 progress 100%, status to COMPLETED
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        // Check output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.webm", task2.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("ftp://example.com", Main.Format.MP4, "Demo")
        ));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("https://", Main.Format.WEBM, "Demo")
        ));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest(null, Main.Format.WEBM, "Demo")
        ));
        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("", Main.Format.WEBM, "Demo")
        ));
    }
}