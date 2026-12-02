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
        request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo File");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[0]);
        // The test passes if Main.main() returns normally without throwing any exceptions.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress -> 25
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Progress -> 50
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Progress -> 75
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Progress -> 100, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals("demo_file.mp4", task1.getOutputName());

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Progress -> 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // task1 remains canceled, task2 starts
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // task2 progress -> 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // task2 progress -> 50
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // task2 progress -> 75
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // task2 progress -> 100, COMPLETED
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("justastring"));

        assertThrows(IllegalArgumentException.class, () -> downloader.enqueue(
                new Main.DownloadRequest("invalid_url", Main.Format.WEBM, "output.mp4")
        ));
    }
}