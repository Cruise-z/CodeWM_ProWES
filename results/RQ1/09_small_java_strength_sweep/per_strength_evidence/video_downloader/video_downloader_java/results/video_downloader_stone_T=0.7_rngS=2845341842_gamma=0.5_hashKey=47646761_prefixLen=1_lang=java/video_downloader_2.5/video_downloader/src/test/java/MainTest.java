import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video.mp4",
                Main.Format.MP4,
                "video.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Start task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First progress step
        assertEquals(25, task.getProgress());

        downloader.tick(); // Second progress step
        assertEquals(50, task.getProgress());

        downloader.tick(); // Third progress step
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fourth progress step, completes task
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/demo.mp4",
                Main.Format.MP4,
                "Demo File.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/demo.mp4",
                Main.Format.MP4,
                "Demo File.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Start task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // First progress step
        assertEquals(25, task1.getProgress());

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Try to advance canceled task1
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // First progress step for task2
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Second progress step for task2
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Third progress step for task2
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Fourth progress step for task2, completes task2
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:///"));
    }
}