import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class MainTest {
    private Main.Downloader downloader;
    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
        request2 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[0]);
        // The test passes if Main.main() returns normally without exceptions
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        
        downloader.tick(); // Transition from PENDING to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress 0 -> 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress 25 -> 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress 50 -> 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress 75 -> 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        
        assertEquals("demo_file.mp4", task1.getOutputName());  // Normalized name

        downloader.tick(); // Transition from PENDING to RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress 0 -> 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());  // Progress is frozen

        // Enqueue another task with the same desired name
        Main.Task task2 = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        
        assertEquals("demo_file_1.mp4", task2.getOutputName());  // Name with collision suffix

        downloader.tick(); // First tick after cancellation does not affect task1 but starts task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // Missing non-empty host

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("invalid_url", Main.Format.MP4, "output.mp4")
        ));
    }
}